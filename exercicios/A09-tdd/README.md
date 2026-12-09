# A09 — Estratégias e Boas Práticas para Testes (TDD)

Exercícios do slide A09 (prof. Victor Sobreira), em Java 17 + JUnit 5 + Mockito,
um pacote por problema em `src/main/java/br/ufu/tms/a09/`:

1. **moedas** — Conversor de moedas: códigos ISO (USD, EUR, BRL, GBP, JPY, AUD,
   CAD, CHF, CNY, ARS, CLP, MXN) e nomes amigáveis ("Dólar Americano",
   "Peso Argentino", ...); conversão por código ou por nome; taxa de câmbio é
   dependência externa (`ProvedorTaxaCambio`) simulada com dublê Mockito nos testes.
2. **senhas** — Validador de senhas: 8+ caracteres, maiúscula, minúscula, número,
   caractere especial e sem espaços; `erros()` lista os critérios não atendidos.
3. **romanos** — Conversão arábico↔romano (1–3999), com `IllegalArgumentException`
   para inválidos (ex.: "XLAC", "IIII", 0, 4000).
4. **unidades** — Comprimento (m/km/cm/mi/in), peso (g/kg/lb/oz) e
   temperatura (C/F/K, com rejeição abaixo do zero absoluto).
5. **velha** — Jogo da velha 3x3: alternância X/O, vitória (linha/coluna/diagonal),
   empate e rejeição de jogadas inválidas (ocupada, fora do tabuleiro, após o fim).
6. **katas** — Três TDD katas à escolha: String Calculator (delimitadores
   customizados, negativos com exceção, ignora >1000), Leap Year e Prime Factors.

## Como rodar

```bash
export JAVA_HOME=~/workspace/.tools/jdk-17.0.21.1+2
~/workspace/.tools/apache-maven-3.9.9/bin/mvn -s ~/workspace/.tools/settings.xml test
```
