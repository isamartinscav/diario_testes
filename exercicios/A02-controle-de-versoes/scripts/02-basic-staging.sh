#!/bin/bash
set -e
source "$(dirname "$0")/comum.sh"
preparar basic-staging
printf 'linha 1\nlinha 2\n' > file.txt
git add file.txt; git commit -qm "Add file.txt"
echo "linha 3 staged" >> file.txt
git add file.txt
echo "linha 4 unstaged" >> file.txt
echo "== mesmo arquivo staged e unstaged =="; git status -s
echo "-- git diff (disco x staging) --"; git diff
echo "-- git diff --cached (staging x ultimo commit) --"; git diff --cached
git restore --staged file.txt
echo "== apos restore --staged (alteracao preservada no disco) =="; git status -s; git diff
git add file.txt
# volta a separar: commita so a versao staged recriada abaixo
git restore file.txt
echo "linha 3 staged" >> file.txt; git add file.txt
echo "linha 4 unstaged" >> file.txt
git commit -qm "Add staged line to file.txt"
echo "== apos commit: so a linha unstaged resta =="; git status -s; git diff; git show HEAD:file.txt
git add file.txt; git commit -qm "Add remaining line to file.txt"
echo "== final =="; git log --oneline; git status; cat file.txt
