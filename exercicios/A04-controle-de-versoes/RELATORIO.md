# A04.2P — Controle de Versões Parte 3: Git Katas

Aluna: Isabelle Martins Cavalcante

Katas do repositório ecode-academy/git-katas indicados nos slides:
basic-stashing, detached-head, reset, squashing e basic-revert.
Os READMEs foram seguidos e o estado inicial de cada kata foi recriado
localmente por scripts próprios reproduzíveis (pasta `scripts/`), um
repositório por kata em `repos/`. As saídas completas (com `bash -x`)
estão em `evidencias/`.

## 1. basic-stashing
Objetivo: guardar trabalho em andamento (staged + unstaged), corrigir bug
em produção e retomar o trabalho.
Comandos principais: `git stash`, correção de `bug.txt` + commit,
`git stash apply` (tudo volta unstaged), `git reset --hard HEAD`,
`git stash apply --index` (restaura staged/unstaged), `git stash drop`.
Resultado final:
```
080ac48 Fix typos in bug.txt
4da6f17 add bug.txt
4b06654 Initial commit
## master
MM file.txt
 M fix.txt
```
Stash vazia após o drop; `file.txt` voltou com alteração staged e unstaged.

## 2. detached-head
Objetivo: sair do estado detached HEAD e criar a branch `the-beginning`
a partir do primeiro commit (`A`), passando por detached HEAD.
Comandos principais: `git status`, `git log --oneline --graph --all`,
`git checkout master`, `git checkout HEAD~3`, `git checkout -b the-beginning`.
Resultado final:
```
* master        c95026d D
  the-beginning ee5cbaa A
```
Working tree limpa, de volta ao `master`.

## 3. reset
Objetivo: comparar `reset --soft`, `--mixed` e `--hard` e depois `revert`,
partindo de 10 commits (1 a 10).
- `--soft HEAD~1`: HEAD volta ao 9; `10.txt` continua staged.
- `--mixed HEAD~1`: HEAD volta ao 8; alterações saem do stage (9.txt e
  10.txt ficam untracked).
- `--hard HEAD~1`: HEAD volta ao 7; `8.txt` é removido da working tree
  (arquivos untracked 9/10 permanecem).
- `git revert HEAD~1`: cria novo commit revertendo o commit 6.
Resultado final:
```
9b54821 Revert "6"
beb4f46 7
483fe44 6
e342bff 5
99695c7 4
174202b 3
16fabee 2
a04b601 1
## master
?? 10.txt
?? 9.txt
```

## 4. squashing
Objetivo: juntar os 5 commits da feature em um só e remover os `\n`
literais de `file.txt` sem criar novo commit.
Comandos principais: `git rebase -i HEAD~5` (pick + 4 squash, mensagem
"Add relevant facts to file.txt"), `sed` removendo `\n`, `git add`,
`git commit --amend --no-edit`.
Resultado final:
```
bd9fad1 Add relevant facts to file.txt
b7ffd89 initial file
```
Working tree limpa; `file.txt` sem os `\n` literais.

## 5. basic-revert
Objetivo: desfazer commits em histórico público com `revert` (sem
reescrever o histórico).
Comandos principais: `git revert HEAD` (desfaz "Overwrite greeting.txt",
restaurando "Original file content") e `git revert <sha>` do commit
"Add credentials to repository" (remove `credentials.txt`).
Resultado final:
```
59da414 Revert "Add credentials to repository"
980d443 Revert "Overwrite greeting.txt"
151c1ad Overwrite greeting.txt
138aa60 Add content to greeting.txt
6bbecc5 Add credentials to repository
d12a1b1 Add file greeting.txt
```
Cada revert ADICIONOU um commit (não removeu). `credentials.txt` saiu da
working tree, mas continua no histórico (`git show` do commit original
ainda o exibe) — revert não apaga o passado.

## Estrutura da entrega
- `scripts/` — 5 scripts reproduzíveis (setup + solução de cada kata)
- `repos/` — repositório final de cada kata
- `evidencias/` — saída completa de cada execução em .txt
- `RELATORIO.md` — este relatório
