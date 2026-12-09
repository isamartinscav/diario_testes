#!/bin/bash
set -e; PS4='+ '; set -x
source "$(dirname "$0")/comum.sh"
novo_repo basic-branching
echo "conteudo inicial" > file.txt
git add file.txt; git commit -qm "Initial commit"
git branch feature
git switch feature
echo "trabalho na feature" > feature.txt
git add feature.txt; git commit -qm "Add feature.txt on feature branch"
git switch master
echo "trabalho no master" > master.txt
git add master.txt; git commit -qm "Add master.txt on master"
git branch -v
git log --oneline --graph --all --decorate
ls
git status
