#!/bin/bash
set -e
source "$(dirname "$0")/comum.sh"
preparar basic-commits
echo "== estado inicial (repositorio vazio) =="; git status
echo "Hello, Git!" > greeting.txt
echo "== apos criar greeting.txt =="; git status -s
git add greeting.txt
echo "== apos git add =="; git status -s; git diff --cached
git commit -qm "Add greeting.txt"
echo "== apos primeiro commit =="; git status -s; git log --oneline
echo "Learning basic commits." >> greeting.txt
git diff
git add greeting.txt; git commit -qm "Add learning note to greeting"
echo "Second file." > file2.txt
git add file2.txt; git commit -qm "Add file2.txt"
echo "== final =="; git log --oneline --decorate; git status; git show --stat HEAD; ls -la
