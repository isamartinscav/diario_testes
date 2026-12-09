#!/bin/bash
set -e
export GIT_AUTHOR_NAME="Isabelle Martins Cavalcante" GIT_AUTHOR_EMAIL="isabelle@example.com"
export GIT_COMMITTER_NAME="Isabelle Martins Cavalcante" GIT_COMMITTER_EMAIL="isabelle@example.com"
BASE="$(cd "$(dirname "$0")/.." && pwd)"

rm -rf "$BASE/repos/basic-stashing"; mkdir -p "$BASE/repos/basic-stashing"; cd "$BASE/repos/basic-stashing"
git init -q -b master
echo "Initial content of the file" > file.txt; touch fix.txt
git add file.txt fix.txt; git commit -qm "Initial commit"
echo "this file haaasss some typos" > bug.txt; git add bug.txt; git commit -qm "add bug.txt"
echo "some changes I made and staged" >> file.txt; git add file.txt
echo "some changes I made and did not stage yet" >> file.txt
echo "changes I did not stage" > fix.txt
echo "== estado inicial =="; git status -s; git log --oneline
git stash
echo "== apos stash =="; git status -s; git stash list
echo "this file has some typos" > bug.txt; git add bug.txt; git commit -qm "Fix typos in bug.txt"
git stash apply
echo "== apos stash apply (tudo unstaged) =="; git status -s
git reset --hard HEAD
git stash apply --index
echo "== apos stash apply --index (staged restaurado) =="; git status -s; git diff --cached; git diff
git stash drop
echo "== final =="; git stash list; git log --oneline; git status
