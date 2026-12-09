#!/bin/bash
set -e; PS4='+ '; set -x
source "$(dirname "$0")/comum.sh"
novo_repo merge-conflict
printf 'linha 1\nversao original\nlinha 3\n' > file.txt
git add file.txt; git commit -qm "Initial commit"
git switch -c feature
printf 'linha 1\nversao da feature\nlinha 3\n' > file.txt
git commit -qam "Change line on feature"
git switch master
printf 'linha 1\nversao do master\nlinha 3\n' > file.txt
git commit -qam "Change same line on master"
git merge feature || echo "merge parou com conflito (esperado)"
git status -s
cat file.txt
printf 'linha 1\nversao do master + versao da feature (conflito resolvido)\nlinha 3\n' > file.txt
git add file.txt
git commit --no-edit
git branch -d feature
cat file.txt
git log --oneline --graph --all --decorate
git status
