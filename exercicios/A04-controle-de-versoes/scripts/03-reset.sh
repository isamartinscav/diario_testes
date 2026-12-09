#!/bin/bash
set -e
export GIT_AUTHOR_NAME="Isabelle Martins Cavalcante" GIT_AUTHOR_EMAIL="isabelle@example.com"
export GIT_COMMITTER_NAME="Isabelle Martins Cavalcante" GIT_COMMITTER_EMAIL="isabelle@example.com"
BASE="$(cd "$(dirname "$0")/.." && pwd)"

rm -rf "$BASE/repos/reset"; mkdir -p "$BASE/repos/reset"; cd "$BASE/repos/reset"
git init -q -b master
for i in $(seq 1 10); do echo "$i" > $i.txt; git add $i.txt; git commit -qm "$i"; done
echo "== inicial =="; git log --oneline; git status -s
git reset --soft HEAD~1
echo "== apos reset --soft HEAD~1 (10.txt staged) =="; git log --oneline; git status -s
git reset --mixed HEAD~1
echo "== apos reset --mixed HEAD~1 (9.txt e 10.txt unstaged/untracked) =="; git log --oneline; git status -s
git reset --hard HEAD~1
echo "== apos reset --hard HEAD~1 (8.txt removido; 9/10 untracked permanecem) =="; git log --oneline; git status -s; ls
git revert --no-edit HEAD~1
echo "== apos revert HEAD~1 (novo commit revertendo o 6) =="; git log --oneline; git status -s; ls
