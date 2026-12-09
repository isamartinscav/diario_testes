#!/bin/bash
set -e
source "$(dirname "$0")/comum.sh"
preparar amend
echo "foo" > foo.txt; echo "bar" > bar.txt
git add foo.txt; git commit -qm "Add foo"
echo "== estado inicial: bar.txt esquecido fora do commit =="; git status -s; git log --oneline; git show --stat HEAD
git add bar.txt
git commit --amend -qm "Add foo and bar"
echo "== final: um unico commit com os dois arquivos =="
git log --oneline; git show --stat HEAD; git status
