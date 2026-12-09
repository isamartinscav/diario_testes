# A08 — Frameworks para Automação de Testes (Parte 3)

Exercícios do slide A08.1P (prof. Victor Sobreira):

1. **Estudar e replicar exemplos de Mockito** — pacote `br.ufu.bingo.exemplos`
   (`ExemplosMockitoTest`): mock, stub (`when/thenReturn`), verify
   (`times`/`never`), argument matchers (`anyInt`, `eq`, `anyString`),
   exceção (`thenThrow`, `doThrow`), stubbing consecutivo, `ArgumentCaptor` e spy.
2. **Bingo Kata com dublês** — três componentes com interfaces, conforme as
   responsabilidades do slide, testados isoladamente com Mockito:
   - `Card` (`BingoCard`): cartão 5×5 (B 1–15, I 16–30, N 31–45, G 46–60,
     O 61–75, centro livre). `mark(n)` retorna sucesso/falha da marcação,
     `markedState()` apresenta o estado das posições, `hasBingo()` detecta
     linha/coluna/diagonal completa.
   - `Caller` (`BingoCaller`): sorteia 1–75 sem repetir, mantém `history()`
     e anuncia vencedores em `announceWinners(...)`.
   - `Bingo` (`BingoGame`): coordena o jogo — recebe cartões, pede o número
     ao `Caller`, marca em todos e verifica/anuncia vencedores a cada rodada.
     Depende só das interfaces, por isso é testado com mocks de `Caller` e `Card`.

## Testes (23, todos passando)

- `BingoCardTest` — 8 testes (marcação, estado, linha/coluna/diagonal, faixas)
- `BingoCallerTest` — 4 testes (sem repetição, histórico, exceção, anúncio com mock de `Card`)
- `BingoGameTest` — 4 testes (mocks de `Caller` e `Card`: rodada, anúncio, sem duplicar vencedor, exceção)
- `exemplos/ExemplosMockitoTest` — 7 testes (exemplos clássicos)

## Como rodar

```bash
mvn test
```

Java 17, JUnit 5 e Mockito (via `pom.xml`).
