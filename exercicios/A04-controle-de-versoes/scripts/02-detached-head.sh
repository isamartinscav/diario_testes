#!/bin/bash
set -e
export GIT_AUTHOR_NAME="Isabelle Martins Cavalcante" GIT_AUTHOR_EMAIL="isabelle@example.com"
export GIT_COMMITTER_NAME="Isabelle Martins Cavalcante" GIT_COMMITTER_EMAIL="isabelle@example.com"
BASE="$(cd "$(dirname "$0")/.." && pwd)"

rm -rf "$BASE/repos/detached-head"; mkdir -p "$BASE/repos/detached-head"; cd "$BASE/repos/detached-head"
git init -q -b master
for x in "file1 A" "file2 B" "file3 C" "file4 D"; do set -- $x; touch $1; git add $1; git commit -qm "$2"; done
git checkout -q HEAD~3
echo "== detached HEAD =="; git status; git log --oneline --graph --all
git checkout master
echo "== de volta ao master =="; git status -sb
# criar branch the-beginning a partir do commit A, passando por detached head
git checkout -q HEAD~3
git checkout -b the-beginning
git checkout master
echo "== final =="; git branch -v; git log --oneline --graph --all; git status
