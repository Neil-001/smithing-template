#!/usr/bin/env bash
cd "$(dirname "$0")/../.." || exit 0
grep -Eq '"stop_hook_active": *true' && exit 0
[ -n "$(git status --porcelain -- ':!*.md')" ] || exit 0
output=$(./gradlew --quiet --continue spotlessApply check 2>&1 >/dev/null) && exit 0
printf '%s\n' "$output" | head -n 60 >&2
exit 2
