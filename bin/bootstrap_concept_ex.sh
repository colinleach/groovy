#!/usr/bin/env bash

# Synopsis:
# Scaffold the files for a new concept exercise and register it in config.json.
#
# Usage (from the repo root):
#   bin/bootstrap_concept_ex.sh [-a author] <exercise-slug>
#
# Example:
#   bin/bootstrap_concept_ex.sh -a colinleach lasagna
#
# The build files (build.gradle and Gradle wrapper) are copied from
# .templates/concept-exercise, which targets Groovy 6 / Spock 2.5 / Gradle 9.
# The exercise is added with status "wip"; fill in concepts, prerequisites
# and the blurb, then run `bin/configlet lint`.

set -euo pipefail
scriptname=$0

help_and_exit() {
    echo >&2 "Scaffold the files for a new concept exercise."
    echo >&2 "Usage: ${scriptname} [-h] [-a author] <exercise-slug>"
    echo >&2 "Where: author is the GitHub username of the exercise creator."
    exit 1
}

die() { echo >&2 "$*"; exit 1; }

command -v jq >/dev/null 2>&1 || die "jq is required but not installed."

[[ -f ./bin/fetch-configlet ]] || die "Run this script from the repo's root directory."

template_dir=".templates/concept-exercise"
[[ -d "${template_dir}" ]] || die "Template directory ${template_dir} not found."

author=''
while getopts :ha: opt; do
    case $opt in
        h) help_and_exit ;;
        a) author=$OPTARG ;;
        ?) echo >&2 "Unknown option: -$OPTARG"; help_and_exit ;;
    esac
done
shift "$((OPTIND - 1))"

(( $# == 1 )) || help_and_exit

slug="$1"
[[ "${slug}" =~ ^[a-z0-9]+(-[a-z0-9]+)*$ ]] || die "Slug must be kebab-case, e.g. 'lasagna' or 'bird-watcher'."

exercise_dir="exercises/concept/${slug}"
[[ -e "${exercise_dir}" ]] && die "${exercise_dir} already exists."

jq -e --arg slug "${slug}" '[.exercises.concept[]?, .exercises.practice[]? | select(.slug == $slug)] | length == 0' \
    config.json > /dev/null || die "An exercise with slug '${slug}' is already in config.json."

# "bird-watcher" -> "Bird Watcher" (display name) and "BirdWatcher" (class name)
name=$(echo "${slug}" | sed -e 's/-/ /g' -e 's/\b\(.\)/\u\1/g')
pascal_slug="${name// /}"

if [[ ! -x bin/configlet ]]; then
    echo "Fetching configlet..."
    ./bin/fetch-configlet
fi
uuid=$(bin/configlet uuid)

echo "Adding ${slug} to config.json..."
jq --arg slug "${slug}" --arg name "${name}" --arg uuid "${uuid}" \
    '.exercises.concept += [{slug: $slug, name: $name, uuid: $uuid, concepts: [], prerequisites: [], status: "wip"}]' \
    config.json > config.json.tmp
mv config.json.tmp config.json

echo "Creating files in ${exercise_dir}..."
mkdir -p "${exercise_dir}"/{.docs,.meta/src/reference/groovy,src/main/groovy,src/test/groovy}

# Build files: build.gradle, gradlew, gradlew.bat, gradle/wrapper/*
cp -r "${template_dir}"/. "${exercise_dir}"/

# Docs
echo "# Introduction" > "${exercise_dir}/.docs/introduction.md"
echo "# Instructions" > "${exercise_dir}/.docs/instructions.md"
echo "# Hints"        > "${exercise_dir}/.docs/hints.md"
echo "# Design"       > "${exercise_dir}/.meta/design.md"

# Exercise metadata
jq -n --arg author "${author}" --arg pascal "${pascal_slug}" '{
    authors: (if $author == "" then [] else [$author] end),
    files: {
        solution: ["src/main/groovy/\($pascal).groovy"],
        test: ["src/test/groovy/\($pascal)Spec.groovy"],
        exemplar: [".meta/src/reference/groovy/\($pascal).groovy"],
        invalidator: ["build.gradle"]
    },
    blurb: ""
}' > "${exercise_dir}/.meta/config.json"

# Groovy sources: compilable placeholders
cat > "${exercise_dir}/src/main/groovy/${pascal_slug}.groovy" <<EOF
class ${pascal_slug} {

}
EOF

cp "${exercise_dir}/src/main/groovy/${pascal_slug}.groovy" \
   "${exercise_dir}/.meta/src/reference/groovy/${pascal_slug}.groovy"

cat > "${exercise_dir}/src/test/groovy/${pascal_slug}Spec.groovy" <<EOF
import spock.lang.*

class ${pascal_slug}Spec extends Specification {

}
EOF

cat <<EOF

Created ${exercise_dir}. Next steps:
  - Fill in concepts, prerequisites and the blurb in config.json and ${exercise_dir}/.meta/config.json.
  - Write the docs, stub, spec and exemplar (.meta/src/reference/groovy/${pascal_slug}.groovy).
  - Run 'bin/configlet lint'.
EOF
