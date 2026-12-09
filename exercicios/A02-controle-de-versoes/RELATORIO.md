# Aula 2.2 — Controle de Versões Parte 1: Git Katas

Aluna: Isabelle Martins Cavalcante

Katas do repositório ecode-academy/git-katas indicados nos slides:
basic-commits, basic-staging, git-tag, ignore, amend e basic-cleaning.
O estado inicial de cada kata foi recriado localmente por scripts próprios
reproduzíveis (pasta `scripts/`, sem executar `setup.sh` de repositório
clonado), um repositório por kata em `repos/`. As saídas completas
(com `bash -x`) estão em `evidencias/`.

## 1. basic-commits
Objetivo: criar arquivos, adicionar à staging area e registrar commits,
observando `git status`, `git diff --cached`, `git log` e `git show`.
Comandos principais: `git init`, `git add greeting.txt`,
`git commit -m "Add greeting.txt"`, alteração + novo commit e
`git add file2.txt` + commit.
Resultado final:
```
ea49ca8 (HEAD -> master) Add file2.txt
3eea7af Add learning note to greeting
60b895e Add greeting.txt
```
Working tree limpa, com `greeting.txt` e `file2.txt` versionados.

## 2. basic-staging
Objetivo: entender as três versões de um arquivo (disco, staging area e
último commit) e commitar só o que está staged.
Comandos principais: alterar `file.txt`, `git add`, alterar de novo,
comparar `git diff` (disco × staging) com `git diff --cached`
(staging × último commit), `git restore --staged` (desfaz o add sem perder
a alteração) e commit apenas da linha staged, deixando a outra para o
commit seguinte.
Resultado final:
```
91bef6f (HEAD -> master) Add remaining line to file.txt
134333d Add staged line to file.txt
b89364d Add file.txt
```
Working tree limpa; durante o kata o arquivo chegou a aparecer como
staged e unstaged ao mesmo tempo (`MM`).

## 3. git-tag
Objetivo: diferenciar tag leve de tag anotada e inspecionar tags.
Estado recriado: commit `dummy commit` com a tag leve `dummy` e commit
`adding more content to dummy.txt` com a tag anotada `dummy2`.
Comandos principais: `git tag`, `git log --oneline --decorate`,
`git show-ref --tags`,
`git for-each-ref refs/tags/dummy2 --format="%(contents)"`
(mensagem: `don't worry, be happy`), `git cat-file -t` (`commit` para a
leve, `tag` para a anotada), `git show` e criação da tag anotada `v1.0`.
Resultado final:
```
6c4a175 (HEAD -> master, tag: v1.0, tag: dummy2) adding more content to dummy.txt
f2a7858 (tag: dummy) dummy commit
```
Working tree limpa; três tags: `dummy`, `dummy2` e `v1.0`.

## 4. ignore
Objetivo: usar `.gitignore` e entender que ele só vale para arquivos ainda
não rastreados.
Comandos principais: criar `foo.s` (aparece untracked), criar `.gitignore`
com `*.s` (some do status) e commitá-lo; commitar `file1.txt`, adicionar
`*.txt` ao `.gitignore` e alterar `file1.txt` (continua aparecendo como
modificado, pois já era rastreado); criar `file2.txt` (ignorado, não
aparece); `git rm --cached file1.txt` (remove do versionamento mantendo o
arquivo no disco).
Resultado final:
```
5d5f32b (HEAD -> master) Add file1.txt
170a30f Add .gitignore
95b648d Initial commit
 M .gitignore
D  file1.txt
```
O status final mostra a alteração do `.gitignore` ainda não commitada e a
remoção staged de `file1.txt`; `foo.s` e `file2.txt` seguem ignorados no
disco.

## 5. amend
Objetivo: incluir no último commit um arquivo esquecido, sem criar commit
novo.
Estado recriado: `foo.txt` commitado ("Add foo") e `bar.txt` fora do
commit. Comandos principais: `git add bar.txt` e
`git commit --amend -m "Add foo and bar"`.
Resultado final:
```
04abc3f (HEAD -> master) Add foo and bar
```
Um único commit contendo `foo.txt` e `bar.txt`; working tree limpa.
Amend reescreve o último commit (novo hash), por isso só deve ser usado
antes de compartilhar o histórico.

## 6. basic-cleaning
Objetivo: remover arquivos não rastreados com `git clean` com segurança.
Estado recriado: `tracked.txt` alterado, `untracked.txt`, diretório
`build/` não rastreado e `debug.log` ignorado via `.gitignore`.
Comandos principais: `git clean -n` e `git clean -nd` (dry-run, só lista o
que seria removido), `git clean -fd` (remove untracked e diretório, mas
não mexe no rastreado nem no ignorado), `git clean -nX`/`-fX` (remove só
os ignorados) e `git restore tracked.txt`.
Resultado final:
```
e165262 (HEAD -> master) Initial commit
```
Working tree limpa; restaram apenas `tracked.txt` e `.gitignore`
versionados.

## Estrutura da entrega
- `scripts/` — 6 scripts reproduzíveis (setup + solução de cada kata) e
  `comum.sh` com a configuração comum
- `repos/` — repositório final de cada kata
- `evidencias/` — saída completa de cada execução em .txt
- `RELATORIO.md` — este relatório
