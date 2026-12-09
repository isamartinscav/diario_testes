#!/bin/bash
set -e
source "$(dirname "$0")/comum.sh"
preparar git-tag
echo "dummy content" > dummy.txt
git add dummy.txt; git commit -qm "dummy commit"
git tag dummy
echo "more content" >> dummy.txt
git add dummy.txt; git commit -qm "adding more content to dummy.txt"
git tag -a dummy2 -m "don't worry, be happy"
echo "== tags existentes =="; git tag; git log --oneline --decorate; git show-ref --tags
echo "== mensagem da tag anotada dummy2 =="
git for-each-ref refs/tags/dummy2 --format="%(contents)"
echo "== tipos: dummy (leve) x dummy2 (anotada) =="
git cat-file -t dummy; git cat-file -t dummy2
git show dummy --stat; git show dummy2 --stat
git tag -a v1.0 -m "Primeira versao do exercicio"
echo "== final =="; git tag -n; git log --oneline --decorate; git status
