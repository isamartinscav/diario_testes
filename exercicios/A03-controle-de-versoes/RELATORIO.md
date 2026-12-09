# Aula 3.2 — Controle de Versões (Parte 2): Git Katas

Katas do ecode-academy/git-katas executados em repositórios locais próprios, um por kata.
O estado inicial de cada exercício foi recriado pelos scripts em `scripts/` (nenhum
`setup.sh` de repositório clonado foi executado). As saídas completas, com comandos e
resultados, estão em `evidencias/` e os repositórios finais em `repos/`.

Para reproduzir qualquer kata: `bash scripts/NN-<kata>.sh` (ele recria o repositório
em `repos/<kata>/` do zero).

## 1. Basic Branching (`scripts/01-basic-branching.sh`)

- **Objetivo:** criar uma branch, commitar nela, voltar ao `master` e commitar outra
  coisa, observando que as branches divergem a partir do commit inicial.
- **Comandos principais:** `git branch feature`, `git switch feature`, commit de
  `feature.txt`, `git switch master`, commit de `master.txt`,
  `git log --oneline --graph --all --decorate`.
- **Resultado:** grafo com duas pontas divergentes — `feature` em `51884f7`
  ("Add feature.txt on feature branch") e `master` (HEAD) em `a0242ca`
  ("Add master.txt on master"), ambas filhas do commit inicial `48c913e`.
  Working tree limpa no `master` (só `file.txt` e `master.txt` presentes).

## 2. Fast-Forward Merge (`scripts/02-ff-merge.sh`)

- **Objetivo:** integrar uma branch que avançou sozinha, sem o `master` ter divergido,
  e perceber que nenhum commit de merge é criado.
- **Comandos principais:** `git switch -c feature`, dois commits em `file.txt`,
  `git switch master`, `git merge feature`, `git branch -d feature`.
- **Resultado:** merge do tipo **Fast-forward** (confirmado na evidência): o `master`
  apenas avançou o ponteiro para `db18fdc` ("Second change on feature"). Histórico
  linear com 3 commits, branch `feature` apagada, working tree limpa.

## 3. 3-Way Merge (`scripts/03-3-way-merge.sh`)

- **Objetivo:** integrar branches que divergiram (cada uma com seu arquivo), gerando
  um commit de merge com dois pais.
- **Comandos principais:** commit de `feature.txt` na `feature`, commit de
  `master.txt` no `master`, `git merge --no-edit feature`.
- **Resultado:** merge automático sem conflito, criando o commit de merge `5ea6cc4`
  ("Merge branch 'feature'") com os dois pais (`d871456` e `38f1f98`). Os dois
  arquivos coexistem no `master`, branch apagada, working tree limpa.

## 4. Merge Conflict (`scripts/04-merge-conflict.sh`)

- **Objetivo:** provocar e resolver um conflito de conteúdo: as duas branches alteram
  a mesma linha de `file.txt`.
- **Comandos principais:** `git merge feature` (para com
  `CONFLICT (content): Merge conflict in file.txt`), inspeção dos marcadores
  `<<<<<<< HEAD` / `=======` / `>>>>>>> feature` no arquivo, edição manual da linha
  para a versão combinada, `git add file.txt` e `git commit --no-edit` para concluir
  o merge.
- **Resultado:** conflito resolvido manualmente — a linha final ficou
  "versao do master + versao da feature (conflito resolvido)", sem marcadores.
  Commit de merge `3123551`, branch apagada, working tree limpa.

## 5. Merge Mergesort (`scripts/05-merge-mergesort.sh`)

- **Objetivo:** mesclar duas versões de uma lista de números e deixar o resultado
  ordenado, como num mergesort: cada branch inseriu números diferentes na lista.
- **Estado inicial:** `numbers.txt` com 1, 4, 7, 10. A `feature` inseriu 2, 5 e 8;
  o `master` inseriu 3, 6 e 9.
- **Comandos principais:** `git merge feature` (conflito em `numbers.txt`, pois os
  dois lados editaram o mesmo trecho), resolução manual com a união dos números em
  ordem crescente, conferência com `sort -c -n numbers.txt`, `git add` e
  `git commit --no-edit`.
- **Resultado:** `numbers.txt` final ordenado de 1 a 10, um por linha
  (verificação "numbers.txt ordenado: OK" na evidência). Commit de merge `1220836`,
  branch apagada, working tree limpa.

## 6. Rebase Branch (`scripts/06-rebase-branch.sh`)

- **Objetivo:** reaplicar o commit da `feature` sobre o `master` já avançado, em vez
  de criar um commit de merge, mantendo o histórico linear.
- **Comandos principais:** commit de `feature.txt` na `feature`, commit de
  `master.txt` no `master`, `git switch feature`, `git rebase master`
  ("Successfully rebased and updated refs/heads/feature"), depois
  `git switch master` e `git merge feature` (fast-forward).
- **Resultado:** histórico linear com 3 commits — inicial `a6995fe`,
  "Add master.txt" `d871456` e "Add feature.txt" reaplicado como `5606248` (hash novo,
  pois o pai mudou). Sem commit de merge, branch apagada, working tree limpa.

## Verificação final

Em todos os seis repositórios, `git status` terminou com "nothing to commit, working
tree clean" e o `git log --oneline --graph --all --decorate` confere com o resultado
descrito acima (saídas completas em `evidencias/`).
