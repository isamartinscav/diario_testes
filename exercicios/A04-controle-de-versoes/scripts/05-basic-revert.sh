#!/bin/bash
set -e
export GIT_AUTHOR_NAME="Isabelle Martins Cavalcante" GIT_AUTHOR_EMAIL="isabelle@example.com"
export GIT_COMMITTER_NAME="Isabelle Martins Cavalcante" GIT_COMMITTER_EMAIL="isabelle@example.com"
BASE="$(cd "$(dirname "$0")/.." && pwd)"

rm -rf "$BASE/repos/basic-revert"; mkdir -p "$BASE/repos/basic-revert"; cd "$BASE/repos/basic-revert"
git init -q -b master
touch greeting.txt; git add greeting.txt; git commit -qm "Add file greeting.txt"
echo "supersecretpassword" > credentials.txt; git add credentials.txt; git commit -qm "Add credentials to repository"
echo "Original file content" > greeting.txt; git add greeting.txt; git commit -qm "Add content to greeting.txt"
echo "This should have been appended to the original content, rather than overwriting it." > greeting.txt; git add greeting.txt; git commit -qm "Overwrite greeting.txt"
echo "== inicial =="; git log --oneline; cat greeting.txt; ls
git revert --no-edit HEAD
echo "== apos revert do ultimo commit (adiciona commit) =="; git log --oneline; cat greeting.txt; ls
CRED=$(git log --format=%H --grep="Add credentials")
git revert --no-edit $CRED
echo "== apos revert das credenciais =="; git log --oneline; ls; git status -s
echo "== git show do commit revertido (ainda no historico) =="; git show --stat $CRED
