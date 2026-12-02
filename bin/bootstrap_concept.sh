#!/usr/bin/env bash

# Synopsis:
# Scaffold the files for a new concept and register it in config.json.
#
# Usage (from the repo root):
#   bin/bootstrap_concept.sh [-a author] <concept-slug>
#
# Example:
#   bin/bootstrap_concept.sh -a colinleach basics
#
# Creates concepts/<slug>/ with introduction.md, about.md, links.json and
# .meta/config.json. Fill in the blurb, docs and links, then run
# `bin/configlet lint`.

set -euo pipefail
scriptname=$0

help_and_exit() {
    echo >&2 "Scaffold the files for a new concept."
    echo >&2 "Usage: ${scriptname} [-h] [-a author] <concept-slug>"
    echo >&2 "Where: author is the GitHub username of the concept's author."
    exit 1
}

die() { echo >&2 "$*"; exit 1; }

command -v jq >/dev/null 2>&1 || die "jq is required but not installed."

[[ -f ./bin/fetch-configlet ]] || die "Run this script from the repo's root directory."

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
[[ "${slug}" =~ ^[a-z0-9]+(-[a-z0-9]+)*$ ]] || die "Slug must be kebab-case, e.g. 'basics' or 'string-formatting'."

concept_dir="concepts/${slug}"
[[ -e "${concept_dir}" ]] && die "${concept_dir} already exists."

jq -e --arg slug "${slug}" '[.concepts[]? | select(.slug == $slug)] | length == 0' \
    config.json > /dev/null || die "A concept with slug '${slug}' is already in config.json."

# "string-formatting" -> "String Formatting"
name=$(echo "${slug}" | sed -e 's/-/ /g' -e 's/\b\(.\)/\u\1/g')

if [[ ! -x bin/configlet ]]; then
    echo "Fetching configlet..."
    ./bin/fetch-configlet
fi
uuid=$(bin/configlet uuid)

echo "Adding ${slug} to config.json..."
jq --arg slug "${slug}" --arg name "${name}" --arg uuid "${uuid}" \
    '.concepts += [{uuid: $uuid, slug: $slug, name: $name}]' \
    config.json > config.json.tmp
mv config.json.tmp config.json

echo "Creating files in ${concept_dir}..."
mkdir -p "${concept_dir}/.meta"

echo "# Introduction" > "${concept_dir}/introduction.md"
echo "# About"        > "${concept_dir}/about.md"

jq -n '[{url: "", description: ""}]' > "${concept_dir}/links.json"

jq -n --arg author "${author}" '{
    authors: (if $author == "" then [] else [$author] end),
    contributors: [],
    blurb: ""
}' > "${concept_dir}/.meta/config.json"

cat <<EOF

Created ${concept_dir}. Next steps:
  - Write introduction.md and about.md, and fill in links.json.
  - Fill in the blurb in ${concept_dir}/.meta/config.json.
  - Add '${slug}' to the concepts/prerequisites of the relevant exercises in config.json.
  - Run 'bin/configlet lint'.
EOF
