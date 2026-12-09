#!/bin/bash
set -e; PS4='+ '; set -x
source "$(dirname "$0")/comum.sh"
novo_repo merge-mergesort
printf '1\n4\n7\n10\n' > numbers.txt
git add numbers.txt; git commit -qm "Initial numbers"
git switch -c feature
printf '1\n2\n4\n5\n7\n8\n10\n' > numbers.txt
git commit -qam "Add 2, 5 and 8"
git switch master
printf '1\n3\n4\n6\n7\n9\n10\n' > numbers.txt
git commit -qam "Add 3, 6 and 9"
git merge feature || echo "merge parou com conflito (esperado)"
git status -s
cat numbers.txt
# resolucao: uniao dos numeros dos dois lados, em ordem crescente
printf '1\n2\n3\n4\n5\n6\n7\n8\n9\n10\n' > numbers.txt
sort -c -n numbers.txt && echo "numbers.txt ordenado: OK"
git add numbers.txt
git commit --no-edit
git branch -d feature
cat numbers.txt
git log --oneline --graph --all --decorate
git status
