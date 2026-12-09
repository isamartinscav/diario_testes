#!/bin/bash
set -e
source "$(dirname "$0")/comum.sh"
preparar basic-cleaning
echo "arquivo rastreado" > tracked.txt
printf '*.log\n' > .gitignore
git add tracked.txt .gitignore; git commit -qm "Initial commit"
echo "lixo" > untracked.txt
mkdir -p build; echo "saida" > build/output.txt
echo "log" > debug.log
echo "alteracao rastreada" >> tracked.txt
echo "== estado inicial =="; git status -s; git status --ignored -s
echo "== git clean -n (dry-run, nao apaga) =="; git clean -n
echo "== git clean -nd (inclui diretorios) =="; git clean -nd
git clean -fd
echo "== apos git clean -fd: restam rastreado alterado e ignorado =="; git status -s; git status --ignored -s; ls -la
echo "== git clean -nX (so ignorados) =="; git clean -nX
git clean -fX
git restore tracked.txt
echo "== final =="; git log --oneline; git status; ls -la
