# Relatórios dos exercícios

Os exercícios estão separados nas pastas `A04-controle-de-versoes`, `A07-code-katas`, `A08-bingo-com-dubles` e `A09-tdd`. Abaixo registro, para cada um, o que foi feito, as dificuldades que enfrentei, como resolvi e o que aprendi.

---

## A04 — Controle de Versões (Git Katas)

### Basic Stashing
- **O que fiz:** guardei alterações em andamento com `git stash`, corrigi e commitei outro arquivo, reapliquei o stash com `git stash apply` e depois com `--index`, e descartei com `git stash drop`.
- **Dificuldades:** entender a diferença entre aplicar o stash restaurando tudo como não staged e usar `--index` para recuperar também o que estava staged. Também confundi no começo se o stash apagava as alterações de vez.
- **Como resolvi:** comparei o `git status` antes e depois de cada forma de aplicar; o arquivo aparecia como `MM` quando parte estava staged e parte não.
- **Aprendizado:** o stash é uma pilha de trabalhos em andamento; aplicar não remove da pilha, só o `drop` (ou o `pop`) remove.

### Detached HEAD
- **O que fiz:** saí do estado de detached HEAD, voltei para a branch principal e criei uma branch nova apontando para um commit antigo.
- **Dificuldades:** entender por que o Git avisa tanto nesse estado e o risco de perder commits feitos sem branch.
- **Como resolvi:** desenhei mentalmente o grafo de commits e vi que o HEAD apontava direto para um commit, sem branch segurando ele.
- **Aprendizado:** detached HEAD serve para olhar o passado; para continuar trabalhando a partir dali, é preciso criar uma branch.

### Reset
- **O que fiz:** desfiz commits usando `git reset --soft`, `--mixed` e `--hard`, e comparei com `git revert`.
- **Dificuldades:** decorar o que cada modo faz com a staging area e com os arquivos no disco; o `--hard` é o que mais assusta porque descarta alterações.
- **Como resolvi:** testei um modo de cada vez observando onde os arquivos iam parar (staged, untracked ou apagados).
- **Aprendizado:** reset reescreve o histórico local; revert cria um commit novo desfazendo outro, sendo mais seguro para histórico já compartilhado.

### Squashing
- **O que fiz:** juntei vários commits em um só com rebase interativo (`git rebase -i`) e ajustei a mensagem final com `git commit --amend`.
- **Dificuldades:** a tela do rebase interativo, com `pick` e `squash`, e o medo de bagunçar o histórico.
- **Como resolvi:** segui o roteiro passo a passo e conferi o `git log` no final, que ficou com um commit único e limpo.
- **Aprendizado:** squash deixa o histórico legível, mas também reescreve commits, então deve ser feito antes de compartilhar.

### Basic Revert
- **O que fiz:** reverti o último commit e também um commit que tinha adicionado um arquivo de credenciais.
- **Dificuldades:** perceber que reverter o commit das credenciais tira o arquivo da árvore atual, mas ele continua existindo no histórico.
- **Como resolvi:** confirmei com `git show` que o conteúdo antigo ainda estava acessível nos commits anteriores.
- **Aprendizado:** revert não apaga segredo vazado; para isso seria preciso reescrever o histórico e trocar a credencial.

---

## A07 — Code Katas

No total foram 86 testes passando. A maior dificuldade geral foi pensar nos cenários de falha, não só nos de sucesso: entradas inválidas, limites e casos de borda.

### Roman Numerals
- **O que fiz:** conversão de arábico para romano e de romano para arábico, de 1 a 3999.
- **Dificuldades:** as combinações subtrativas (IV, IX, XL, XC, CD, CM) e rejeitar formas inválidas como `IIII`, `VX` e `IC`, que uma conversão ingênua aceitaria.
- **Como resolvi:** validei o numeral romano regenerando a forma canônica e comparando com a entrada.
- **Aprendizado:** testar a ida e a volta (round-trip) pega erros que um teste isolado não pega.

### Fizz Buzz
- **O que fiz:** múltiplos de 3 viram "Fizz", de 5 viram "Buzz", de ambos "FizzBuzz".
- **Dificuldades:** pouca no código; a dificuldade foi não testar só os casos óbvios.
- **Como resolvi:** incluí 0, negativos e números grandes nos testes.
- **Aprendizado:** até problema simples merece teste de borda.

### Rock Paper Scissors
- **O que fiz:** todas as combinações de pedra, papel e tesoura, com empate.
- **Dificuldades:** organizar as regras sem virar uma cadeia confusa de `if`s.
- **Como resolvi:** modelei cada jogada sabendo de quem ela ganha.
- **Aprendizado:** uma boa modelagem deixa o teste quase trivial: todas as 9 combinações.

### Bingo
- **O que fiz:** sorteio das 75 bolas sem repetição, cartela 5x5 e verificação de bingo por linha, coluna e diagonal.
- **Dificuldades:** garantir que nenhuma bola se repete e montar cartelas válidas para testar vitória sem depender de sorteio aleatório.
- **Como resolvi:** separei o sorteio da cartela e montei cenários fixos nos testes.
- **Aprendizado:** aleatoriedade precisa ser isolada para o teste ser determinístico.

### Berlin Clock
- **O que fiz:** representação do relógio de Berlim nas 5 fileiras de lâmpadas.
- **Dificuldades:** entender a regra de cada fileira (horas de 5 em 5, horas unitárias, minutos de 5 em 5 com quartos destacados, minutos unitários e segundos).
- **Como resolvi:** testei horários conhecidos, como 00:00:00, 13:17:01 e 23:59:59, e horários inválidos.
- **Aprendizado:** quando a regra é visual, exemplos concretos valem mais que tentar deduzir tudo de cabeça.

### Kata09 — Back to the Checkout
- **O que fiz:** caixa com preços e ofertas (A: 50, 3 por 130; B: 30, 2 por 45; C: 20; D: 15), itens escaneados em qualquer ordem.
- **Dificuldades:** aplicar a oferta só nos grupos completos e somar o resto pelo preço normal, sem depender da ordem de leitura.
- **Como resolvi:** contei quantidades por item e calculei grupos completos mais resto.
- **Aprendizado:** os exemplos clássicos do kata (totais conhecidos para sequências dadas) funcionam como especificação executável.

---

## A08 — Bingo com dublês (Mockito)

Foram 23 testes passando, incluindo exemplos clássicos de Mockito.

### Card
- **O que fiz:** cartela 5x5 (B-I-N-G-O, centro livre), marcação retornando sucesso ou falha, estado das posições e detecção de bingo.
- **Dificuldades:** definir a interface pensando no que os outros componentes precisam, sem expor a matriz interna.
- **Aprendizado:** interface bem desenhada facilita testar isolado.

### Caller
- **O que fiz:** sorteio de 1 a 75 sem repetir, histórico dos números chamados e anúncio dos vencedores.
- **Dificuldades:** testar o anúncio sem depender de cartelas reais.
- **Como resolvi:** usei mock de `Card` para simular cartela vencedora e não vencedora.
- **Aprendizado:** o dublê deixa testar só a responsabilidade do Caller.

### Bingo
- **O que fiz:** coordenação do jogo: inicializa cartelas, pede números ao Caller, marca nas cartelas e verifica vencedores a cada rodada.
- **Dificuldades:** testar a coordenação sem montar o jogo inteiro de verdade.
- **Como resolvi:** mocks de `Caller` e `Card`, verificando com `verify` se as chamadas aconteceram, se o vencedor não é anunciado duas vezes e se exceção do Caller propaga.
- **Aprendizado:** com dublês, testo comportamento e interação, não só resultado final.

### Exemplos de Mockito
- **O que fiz:** mock, stub, `verify` com `times`/`never`, argument matchers, exceção com `thenThrow`/`doThrow`, stubbing consecutivo, `ArgumentCaptor` e spy.
- **Dificuldades:** diferenciar mock de spy e lembrar que stub sem uso pode gerar aviso de strict stubs.
- **Aprendizado:** cada recurso tem um uso claro; o captor, por exemplo, serve para inspecionar o argumento que foi passado.

---

## A09 — Praticando com TDD

Foram 65 testes passando. A dificuldade geral foi manter a disciplina do ciclo: escrever o teste antes, ver falhar, implementar o mínimo e refatorar.

### Conversor de moedas
- **O que fiz:** conversão entre moedas por código ISO (USD, EUR, BRL, GBP, JPY, AUD, CAD, CHF, CNY, ARS, CLP, MXN) e também pelo nome amigável ("Dólar Americano", "Peso Argentino", "Peso Chileno"), com a taxa de câmbio vindo de uma dependência externa simulada com dublê.
- **Dificuldades:** a taxa é dinâmica e externa, então não fazia sentido fixar valores no código; também precisei aceitar o nome da moeda, porque o usuário nem sempre conhece o código.
- **Como resolvi:** criei uma interface de provedor de taxa e nos testes usei mock retornando, por exemplo, 5.0 para USD→BRL (10 USD viram 50 BRL). Conversão da mesma moeda não consulta o provedor.
- **Aprendizado:** dependência externa se isola atrás de interface e se simula com dublê.

### Validador de senhas
- **O que fiz:** validação de pelo menos 8 caracteres, maiúscula, minúscula, número, caractere especial e proibição de espaços, listando os critérios faltantes.
- **Dificuldades:** não parar no primeiro erro; o usuário precisa saber tudo o que falta.
- **Como resolvi:** cada critério virou uma verificação independente que acumula mensagens.
- **Aprendizado:** um teste por critério deixa claro qual regra quebrou.

### Conversão arábicos–romanos
- **O que fiz:** conversão nos dois sentidos, incluindo combinações como MMXXIV (2024) e 159 (CLIX), com exceção para entradas inválidas como "XLAC".
- **Dificuldades:** o mesmo problema do kata de romanos, agora com a exigência de lançar exceção em vez de retornar algo errado.
- **Aprendizado:** entrada inválida deve falhar de forma explícita e testável com `assertThrows`.

### Conversor de unidades
- **O que fiz:** comprimento (m, km, cm, mi, in), peso (g, kg, lb, oz) e temperatura (C, F, K).
- **Dificuldades:** temperatura não é conversão proporcional simples como comprimento e peso, por causa do deslocamento entre escalas; também precisei rejeitar temperatura abaixo do zero absoluto.
- **Como resolvi:** converti tudo para uma unidade base de cada grandeza e tratei temperatura com as fórmulas próprias.
- **Aprendizado:** nem toda conversão é multiplicar por um fator; o teste de ida e volta ajuda a conferir.

### Jogo da velha
- **O que fiz:** tabuleiro 3x3, alternância entre X e O, vitória por linha, coluna e diagonal, empate e rejeição de jogadas inválidas (posição ocupada, fora do tabuleiro ou após o fim do jogo).
- **Dificuldades:** controlar o estado do jogo: de quem é a vez, se já acabou e se a jogada é permitida.
- **Como resolvi:** validei a jogada antes de aplicar e verifiquei vitória/empate logo após cada movimento.
- **Aprendizado:** regras de estado pedem testes de sequência, não só de jogada isolada.

### TDD Katas escolhidos
- **String Calculator:** soma de números separados por delimitadores, incluindo delimitador customizado (`//;`, `//[***]`, `//[*][%]`), exceção listando todos os negativos e ignorar números maiores que 1000. A dificuldade foi a evolução gradual das regras; resolvi um requisito por vez, como o kata propõe.
- **Leap Year:** ano bissexto com as regras de divisível por 4, exceção dos séculos e exceção da exceção (divisível por 400). A dificuldade foi não esquecer os casos 1900 e 2000.
- **Prime Factors:** decomposição em fatores primos. A dificuldade foi o caso do número 1 e garantir a ordem crescente dos fatores.
- **Aprendizado:** kata é para repetir o ciclo TDD em problema pequeno até virar hábito.

---

## A02 — Controle de Versões, Parte 1 (Git Katas)

### Basic Commits
- **O que fiz:** criei arquivos e registrei três commits, conferindo o histórico com `git log` e o estado com `git status`.
- **Dificuldades:** no início, lembrar a ordem: alterar, adicionar à staging area e só então commitar. Também precisei prestar atenção nas mensagens de commit.
- **Aprendizado:** commit grava o que está na staging area, não simplesmente o que está salvo no disco.

### Basic Staging
- **O que fiz:** deixei o mesmo arquivo staged e unstaged ao mesmo tempo, comparei `git diff` com `git diff --cached`, usei `git restore --staged` e commitei só a parte preparada.
- **Dificuldades:** foi a parte mais confusa: entender que um arquivo pode ter três versões ao mesmo tempo (disco, staging e último commit) e aparecer duplicado no status. Também tive dificuldade com redirecionamento acidental no terminal.
- **Como resolvi:** li as seções do `git status` com calma antes de decidir o próximo comando e comparei as saídas dos dois diffs.
- **Aprendizado:** `git diff` compara disco com staging; `git diff --cached` compara staging com o último commit. `git restore --staged` desfaz o add sem perder a alteração.

### Tags
- **O que fiz:** identifiquei a tag leve e a tag anotada existentes, li a mensagem da anotada ("don't worry, be happy") e criei uma tag anotada nova.
- **Dificuldades:** diferenciar tag leve de anotada e saber qual comando mostra a mensagem.
- **Como resolvi:** usei `git show-ref --tags`, `git for-each-ref` e conferi o tipo do objeto apontado.
- **Aprendizado:** tag anotada é um objeto próprio, com mensagem e autor; tag leve é só um nome apontando para um commit.

### Ignore
- **O que fiz:** criei regra `*.s` no `.gitignore`, testei com arquivo novo, depois regra para `.txt` e removi arquivo já rastreado com `git rm --cached`.
- **Dificuldades:** entender por que arquivo já rastreado continua aparecendo mesmo depois de entrar no `.gitignore`.
- **Como resolvi:** comparei o comportamento de arquivo novo (ignorado) com o já versionado (continua rastreado até sair do índice).
- **Aprendizado:** `.gitignore` só vale para arquivos não rastreados; para parar de versionar sem apagar do disco, usa-se `git rm --cached`.

### Amend
- **O que fiz:** incluí um arquivo esquecido no último commit usando `git commit --amend`, ficando um único commit.
- **Dificuldades:** o receio de "reescrever" um commit e quando isso é aceitável.
- **Aprendizado:** amend é ótimo para corrigir o commit mais recente antes de compartilhar; depois de publicado, vira problema para quem já baixou.

### Basic Cleaning
- **O que fiz:** listei o que seria removido com `git clean -n`/`-nd`, removi não rastreados com `-fd` e o ignorado com `-fX`.
- **Dificuldades:** medo de apagar algo importante, já que clean não tem desfazer.
- **Como resolvi:** sempre rodei o dry-run antes e li a lista.
- **Aprendizado:** `git clean` mexe só em não rastreados (e ignorados com `-X`); o `-n` antes é obrigatório na minha rotina.

---

## A03 — Controle de Versões, Parte 2 (Git Katas)

### Basic Branching
- **O que fiz:** criei uma branch feature e fiz commits divergentes nela e na principal a partir do mesmo commit inicial.
- **Dificuldades:** visualizar que as branches são só ponteiros móveis para commits.
- **Como resolvi:** acompanhei com `git log --graph --all` onde cada branch estava.
- **Aprendizado:** branch é barata porque não copia arquivos, só aponta para um commit.

### FF-Merge
- **O que fiz:** integrei a feature na principal com merge fast-forward e apaguei a branch.
- **Dificuldades:** entender por que não foi criado commit de merge.
- **Aprendizado:** quando a principal não avançou, o Git só move o ponteiro para frente; histórico continua linear.

### 3-Way Merge
- **O que fiz:** merge de branches que avançaram em arquivos diferentes, gerando commit de merge com dois pais.
- **Dificuldades:** entender o papel do ancestral comum na comparação de três vias.
- **Aprendizado:** o Git compara cada lado com a base comum; sem tocar nas mesmas linhas, junta sozinho.

### Merge Conflict
- **O que fiz:** provoquei conflito na mesma linha, inspecionei os marcadores, resolvi manualmente combinando as versões e concluí o merge.
- **Dificuldades:** ler os marcadores `<<<<<<<`, `=======` e `>>>>>>>` sem apagar a parte errada, e lembrar de adicionar o arquivo resolvido antes de commitar.
- **Como resolvi:** editei o arquivo deixando a versão combinada, conferi o conteúdo e só então finalizei.
- **Aprendizado:** conflito não é erro do Git; é ele pedindo uma decisão que só eu posso tomar.

### Merge Mergesort
- **O que fiz:** cada branch inseriu números diferentes na mesma lista; resolvi o conflito com a união ordenada de 1 a 10 e conferi a ordenação.
- **Dificuldades:** não perder nenhum número ao juntar as duas inserções e manter a ordem crescente.
- **Como resolvi:** juntei os dois conjuntos e validei a lista final ordenada antes de commitar.
- **Aprendizado:** em conflito, a resolução certa pode ser combinar os dois lados, não escolher um.

### Rebase
- **O que fiz:** reapliquei o commit da feature sobre a principal atualizada e integrei com fast-forward, sem commit de merge.
- **Dificuldades:** entender por que o hash do commit muda no rebase e a diferença para o merge.
- **Aprendizado:** rebase reescreve os commits sobre uma nova base, deixando histórico linear; merge preserva o caminho como ele aconteceu.
