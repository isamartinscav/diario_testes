# Roteiro do vídeo (máximo 15 minutos)

Grave com suas palavras, mostrando a tabela e, quando ajudar, a pasta da atividade no Git. Tempos sugeridos somam cerca de 13–14 minutos, deixando margem.

## Abertura (0:00–0:40)
- Se apresente, diga a disciplina e que vai repassar as atividades registradas no diário, comentando a autoavaliação de cada bloco.
- Explique que a tabela traz aula, atividade, autoavaliação, justificativa, data/hora e link do registro.

## Controle de Versões, Parte 1 — Aula 2.2 (0:40–3:00)
- Basic Commits e Basic Staging: o que aprendeu sobre staging area; comente a dificuldade de o arquivo estar staged e unstaged ao mesmo tempo e a diferença entre `git diff` e `git diff --cached`.
- Tags: diferença entre tag leve e anotada.
- Ignore: por que arquivo já rastreado não some só com `.gitignore` e o uso do `git rm --cached`.
- Amend e Cleaning: corrigir o último commit e o cuidado de usar dry-run antes do `git clean`.
- Feche o bloco justificando sua autoavaliação nessas atividades.

## Controle de Versões, Parte 2 — Aula 3.2 (3:00–5:20)
- Branching e FF-Merge: branch como ponteiro e por que o fast-forward não cria commit de merge.
- 3-Way Merge: papel do ancestral comum.
- Merge Conflict e Mergesort: como resolveu os conflitos, combinando os dois lados em vez de escolher um.
- Rebase: diferença para merge e por que o hash muda.
- Justifique a autoavaliação do bloco.

## Controle de Versões, Parte 3 — Aula 4.2 (5:20–7:20)
- Stashing: guardar, reaplicar com e sem `--index` e descartar.
- Detached HEAD: risco de commit sem branch.
- Reset: diferença entre `--soft`, `--mixed`, `--hard` e `revert`.
- Squashing: histórico legível reescrevendo commits.
- Basic Revert: reverter não apaga segredo do histórico.
- Justifique a autoavaliação do bloco.

## Code Katas — Aula 7 (7:20–9:40)
- Passe pelos seis katas (Roman Numerals, Fizz Buzz, Rock Paper Scissors, Bingo, Berlin Clock e Back to the Checkout) dizendo a regra de cada um em uma frase.
- Destaque a dificuldade geral: pensar nos cenários de falha e de borda, não só nos de sucesso. Cite um exemplo, como rejeitar `IIII` nos romanos ou aplicar a oferta só em grupos completos no checkout.
- Mencione o total de testes da aula e justifique a autoavaliação.

## Bingo com dublês — Aula 8 (9:40–11:20)
- Explique a divisão em Card, Caller e Bingo, cada um com sua interface e responsabilidade.
- Conte como os mocks permitiram testar cada componente isolado e verificar interações com `verify`.
- Cite os exemplos de Mockito praticados e justifique a autoavaliação.

## TDD — Aula 9 (11:20–13:40)
- Explique o ciclo teste antes, implementação mínima e refatoração.
- Passe pelos problemas: conversor de moedas com taxa simulada por dublê, validador de senhas, romanos com exceções, conversor de unidades, jogo da velha e os três katas escolhidos.
- Destaque uma dificuldade, como a temperatura não ser conversão proporcional simples.
- Justifique a autoavaliação.

## Fechamento (13:40–14:20)
- Recapitule o que mais evoluiu: controle de versões, testes de borda, dublês e TDD.
- Diga onde estão os registros (links na tabela) e encerre.
