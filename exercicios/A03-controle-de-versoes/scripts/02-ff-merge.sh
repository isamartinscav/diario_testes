#!/bin/bash
set -e; PS4='+ '; set -x
source "$(dirname "$0")/comum.sh"
novo_repo ff-merge
echo "base" > file.txt; git add file.txt; git commit -qm "Initial commit"
git switch -c feature
echo "primeira alteracao" >> file.txt; git commit -qam "First change on feature"
echo "segunda alteracao" >> file.txt; git commit -qam "Second change on feature"
git switch master
git log --oneline --graph --all --decorate
git merge feature
git branch -d feature
cat file.txt
git log --oneline --graph --all --decorate
git status
