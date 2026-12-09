# A07 — Frameworks para Automação de Testes (Parte 2): Code Katas

Exercícios dos slides A07.1P (Práticas Complementares), implementados em Java 17 com testes JUnit 5, um pacote por kata em `src/main/java/br/ufu/katas/`, com cenários de sucesso e de falha (entradas inválidas).

## Katas

1. **Roman Numerals** (`romannumerals/RomanNumerals.java`) — conversão de inteiro (1–3999) para numeral romano e o inverso, rejeitando formas não canônicas (ex.: `IIII`, `VX`, `IC`) e valores fora do intervalo.
2. **Fizz Buzz** (`fizzbuzz/FizzBuzz.java`) — múltiplos de 3 → `Fizz`, de 5 → `Buzz`, de 15 → `FizzBuzz`; sequência em intervalo; rejeita números não positivos e intervalos inválidos.
3. **Rock Paper Scissors** (`rockpaperscissors/RockPaperScissors.java`) — pedra/papel/tesoura com enums `Move` e `Result`, todas as combinações e empate; rejeita jogada nula.
4. **Bingo** (`bingo/Bingo.java`) — bingo de 75 bolas (B=1–15, I=16–30, N=31–45, G=46–60, O=61–75): sorteador sem repetição, cartela 5×5 com centro livre, marcação e detecção de bingo por linha, coluna e diagonal; valida letra/número, colunas da cartela e repetições.
5. **Berlin Clock** (`berlinclock/BerlinClock.java`) — converte `HH:MM:SS` nas 5 fileiras do relógio de Berlim (segundos, 5h, 1h, 5min com quartos em vermelho, 1min); rejeita horários inválidos.
6. **Kata09: Back to the Checkout** (`checkout/CheckOut.java`) — caixa com preços especiais (A=50, 3 por 130; B=30, 2 por 45; C=20; D=15), total incremental e independente da ordem de leitura; rejeita item desconhecido.

## Como rodar

```bash
mvn test
```

## Resultado dos testes

**86 testes, 0 falhas, 0 erros** (BUILD SUCCESS):

| Kata | Testes |
|---|---|
| Roman Numerals | 27 |
| Fizz Buzz | 15 |
| Rock Paper Scissors | 5 |
| Bingo | 8 |
| Berlin Clock | 12 |
| Back to the Checkout | 19 |
| **Total** | **86** |
