#!/bin/bash
set -e
export GIT_AUTHOR_NAME="Isabelle Martins Cavalcante" GIT_AUTHOR_EMAIL="isabelle@example.com"
export GIT_COMMITTER_NAME="Isabelle Martins Cavalcante" GIT_COMMITTER_EMAIL="isabelle@example.com"
BASE="$(cd "$(dirname "$0")/.." && pwd)"

rm -rf "$BASE/repos/squashing"; mkdir -p "$BASE/repos/squashing"; cd "$BASE/repos/squashing"
git init -q -b master
touch alsoafile.txt; git add alsoafile.txt; git commit -qm "initial file"
printf 'This is a relevant fact\n\n' > file.txt; git add file.txt; git commit -qm "Add relevant fact"
printf 'This is also relevant\n\n' >> file.txt; git commit -qam "Add more relevancy"
printf 'Perhaps this is the most relevant\n\n' >> file.txt; git commit -qam "most relevant!"
printf 'This is the prime directive\n\n' >> file.txt; git commit -qam "add prime directive"
echo "NEVER change public history" >> file.txt; git commit -qam "add the word!"
echo "== inicial =="; git log --oneline; cat file.txt
# squash dos 5 commits via rebase interativo nao-interativo (sequence editor)
export GIT_SEQUENCE_EDITOR="sed -i -e '2,\$s/^pick/squash/'"
export GIT_EDITOR="printf 'Add relevant facts to file.txt\n\nSquash dos cinco commits da feature em um unico commit.\n' >"
git rebase -i HEAD~5
unset GIT_SEQUENCE_EDITOR GIT_EDITOR
echo "== apos squash =="; git log --oneline; cat file.txt
# limpar os \n literais sem novo commit: amend
sed -i 's/\\n//g' file.txt
git add file.txt
git commit --amend --no-edit
echo "== final =="; git log --oneline; git show --stat HEAD; cat file.txt; git status
