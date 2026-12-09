#!/bin/bash
set -e; PS4='+ '; set -x
source "$(dirname "$0")/comum.sh"
novo_repo rebase-branch
echo "base" > file.txt; git add file.txt; git commit -qm "Initial commit"
git switch -c feature
echo "arquivo da feature" > feature.txt; git add feature.txt; git commit -qm "Add feature.txt"
git switch master
echo "arquivo do master" > master.txt; git add master.txt; git commit -qm "Add master.txt"
git log --oneline --graph --all --decorate
git switch feature
git rebase master
git log --oneline --graph --all --decorate
git switch master
git merge feature
git branch -d feature
ls
git log --oneline --graph --all --decorate
git status
