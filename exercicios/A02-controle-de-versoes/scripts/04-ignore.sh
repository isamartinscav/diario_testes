#!/bin/bash
set -e
source "$(dirname "$0")/comum.sh"
preparar ignore
echo "conteudo inicial" > README.md
git add README.md; git commit -qm "Initial commit"
touch foo.s
echo "== passo 3: foo.s criado, status =="; git status -s
echo "*.s" > .gitignore
echo "== passo 5: .gitignore com *.s, status =="; git status -s
git add .gitignore; git commit -qm "Add .gitignore"
echo "primeiro arquivo de texto" > file1.txt
git add file1.txt; git commit -qm "Add file1.txt"
echo "*.txt" >> .gitignore
echo "== passo 9: *.txt no .gitignore, status =="; git status -s
echo "alteracao em file1" >> file1.txt
echo "== passo 11: file1.txt alterado (continua rastreado) =="; git status -s
echo "segundo arquivo de texto" > file2.txt
echo "== passo 12: file2.txt novo (ignorado) =="; git status -s; git status --ignored -s
git rm --cached file1.txt
echo "== passo 14: apos git rm --cached file1.txt =="; git status -s; ls -la
echo "== final =="; git log --oneline; git status; cat .gitignore
