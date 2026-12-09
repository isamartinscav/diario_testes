# Diário de Atividades Bônus — TMS 2026/2

Registro semanal das atividades bônus da disciplina, conforme pedido no plano de curso: relato do que foi feito, o que ficou pendente, o que impediu e o que será feito a seguir, com as "provas" que sustentam a pontuação.

---

## Semana 1 — 31/08 a 06/09

### O que fiz
- (exemplo) Instalei e configurei o Git, testei `git init` e `git clone` conforme a Atividade 3 da Aula 2.1




## Dia 16/09/2026

### O que fiz
- resolvi os exercicios do git-kata: Basic Commits, git-katas: Basic Staging do slide 2.2_controle de versões. 
Testei os comandos git status, git log, git add e git commit
- pratiquei o kata basic-staging e os comandos git diff e git restore

### Principal aprendizado
-  git commit grava o que está na staging area, não o que está no disco. Por isso é preciso dar git add de novo sempre que o arquivo for alterado depois do último add

- git diff comparado com git diff --staged, git dif --staged mostra o que preparei, mas n commitou ainda por isso apareceu em branco no terminal

-  git diff compara o disco com a staging area.
- git diff --staged compara a staging area com o último commit.
- Um arquivo pode ter três versões diferentes ao mesmo tempo (disco,
  staging, commit), e por isso pode aparecer duplicado no git status.
- git restore --staged desfaz o git add sem perder a alteração no disco.
- git restore (sem --staged) descarta a alteração do disco de vez

### o que tive dificuldade

- na aula não consegui realizar os exercícios pois estava com dificuldades para realizar.
- tive dificuldades no inicio com source setup.sh, estava na pasta errada, no ex 13-14 editei o arquivo e foi direto pro git commit sem rodar git add antes, so percebi comparando git cat com git show head.
- preciso ler mais a leitura das seções do status antes de decidir o proximo comando.
- nas partes que tive dificuldade utilizei IA para me auxiliar no entendimento do que estava acontecendo e onde eu estava errando
 
- no kata staging tive redirecionamento acidental no terminal 1>2, tive dificuldade também para compreender o que estava acontecendo nos comandos git diff e git diff --staged

### git tags
Relatório de Atividade Prática — Git Tags

1. Objetivo

O objetivo da atividade foi aprender a utilizar tags no Git para identificar versões e commits específicos de um repositório, além de compreender a diferença entre tags leves (lightweight tags) e tags anotadas (annotated tags).

2. Preparação do ambiente

Inicialmente, foi realizado o download do repositório por meio do comando:

bash
git clone https://github.com/eficode-academy/git-katas.git


Em seguida, foi acessada a pasta do exercício:

bash
cd git-katas/git-tag


Para preparar o ambiente, foi executado o script:

bash
source setup.sh


O script inicializou um repositório Git dentro da pasta exercise e criou dois commits iniciais. O primeiro commit foi identificado pelo hash f3a9a98, com a mensagem dummy commit. O segundo foi identificado pelo hash 0fdc8c3, com a mensagem adding more content to dummy.txt.

3. Verificação do estado do repositório

Foi utilizado o comando:

bash
git status


O resultado apresentou a mensagem nothing to commit, working tree clean, indicando que não havia alterações pendentes naquele momento.

Em seguida, foi executado:

bash
git tag


Foram identificadas inicialmente duas tags: dummy e dummy2.

4. Análise do histórico e das tags

Para visualizar os commits e as tags associadas, foi utilizado:

bash
git log --oneline --decorate


O resultado mostrou que a tag dummy estava associada ao commit f3a9a98, enquanto dummy2 aparecia associada ao commit 0fdc8c3, que era o commit atual naquele momento.

Também foi executado:

bash
git show-ref --tags


Esse comando permitiu consultar as referências das tags e seus respectivos hashes.

5. Identificação da mensagem de uma tag anotada

Para consultar o conteúdo da anotação da tag dummy2, foi executado:

bash
git for-each-ref refs/tags/dummy2 --format="%(contents)"


O resultado obtido foi:

text
don't worry, be happy


Assim, foi identificada a mensagem associada à tag anotada dummy2.

6. Comandos estudados

Durante a atividade, foram explorados comandos importantes para o gerenciamento de tags:

git tag: lista as tags existentes.
git log --oneline --decorate: apresenta o histórico resumido dos commits e as referências associadas.
git show-ref --tags: lista as referências das tags e seus hashes.
git show NOME_DA_TAG: apresenta detalhes do objeto apontado pela tag.
git for-each-ref: permite consultar informações específicas das referências.
git tag -a NOME -m "MENSAGEM": cria uma tag anotada.
git tag NOME HASH: cria uma tag para um commit específico.
git tag -d NOME: exclui uma tag local.
7. Conclusão

A atividade permitiu compreender como as tags são utilizadas para identificar commits importantes em um repositório Git. Também foi possível observar a associação entre tags e commits, consultar referências e identificar a mensagem de uma tag anotada.

Conclui-se que as tags são recursos úteis para organizar versões de projetos, facilitar a identificação de pontos importantes no histórico e apoiar o controle de versões durante o desenvolvimento de software.

Observação: as etapas de criação de tags adicionais foram utilizadas como prática complementar. Antes da entrega, é necessário confirmar quais tarefas restantes do roteiro oficial foram concluídas e incluir os respectivos registros ou capturas de tela, caso sejam exigidos.

### RELATÓRIO DE ATIVIDADE PRÁTICA — GIT IGNORE


1. Objetivo

O objetivo desta atividade foi compreender o funcionamento do arquivo .gitignore no Git, aprender a ignorar arquivos por extensão, identificar a diferença entre arquivos rastreados e não rastreados e utilizar o comando git rm --cached para remover arquivos do controle de versão sem apagá-los do computador.

2. Preparação do ambiente

Inicialmente, foi acessado o repositório de exercícios Git Katas. Em seguida, foi executado o script de configuração:

bash
source setup.sh


O script criou um repositório Git para a atividade, configurou a branch master e preparou os arquivos necessários para a realização dos exercícios.

3. Desenvolvimento da atividade
3.1. Criação do arquivo foo.s

Foi criado o arquivo foo.s utilizando o comando:

bash
touch foo.s


Em seguida, foi utilizado git status para verificar o estado do repositório. Antes de configurar o arquivo .gitignore, o arquivo foo.s aparecia como não rastreado.

3.2. Criação do arquivo .gitignore

Foi criado o arquivo .gitignore com a seguinte regra:

text
*.s


Essa regra indica ao Git que arquivos com a extensão .s devem ser ignorados quando ainda não estão sendo rastreados.

O comando git status foi utilizado novamente para verificar o comportamento do Git após a inclusão da regra.

3.3. Commit do arquivo .gitignore

O arquivo .gitignore foi adicionado à área de preparação e registrado no histórico utilizando os comandos:

bash
git add .gitignore
git commit -m "Add .gitignore"


Essa etapa permitiu registrar a configuração de arquivos ignorados no repositório.

3.4. Rastreamento de file1.txt

O arquivo file1.txt foi adicionado ao controle de versão e registrado por meio de um commit:

bash
git add file1.txt
git commit -m "Add file1.txt"


Posteriormente, foi adicionada ao .gitignore a regra:

text
*.txt


Essa regra faz com que arquivos .txt que ainda não estejam sendo rastreados sejam ignorados pelo Git.

3.5. Alteração de um arquivo rastreado

Ao modificar file1.txt, foi possível compreender que a regra .gitignore não deixa de rastrear arquivos que já fazem parte do histórico do Git.

Mesmo que a extensão .txt esteja na lista de arquivos ignorados, o Git continua identificando alterações em arquivos previamente rastreados.

3.6. Criação de file2.txt

Foi criado o arquivo file2.txt para observar o comportamento da regra *.txt.

Diferentemente de file1.txt, esse novo arquivo não havia sido adicionado anteriormente ao controle de versão. Por isso, o Git o ignorou de acordo com a regra configurada no .gitignore.

3.7. Remoção de file1.txt do controle de versão

Foi estudado o comando:

bash
git rm --cached file1.txt


Esse comando remove o arquivo da área de controle de versão do Git, mantendo sua cópia no diretório de trabalho. Dessa forma, o arquivo pode continuar existindo no computador sem permanecer rastreado pelo repositório.

3.8. Criação de file3.txt e uso de exceção

Na última etapa, foi criado o arquivo file3.txt e adicionada a seguinte regra ao .gitignore:

text
!file3.txt


O ponto de exclamação representa uma exceção à regra de ignorar. Assim, o arquivo file3.txt pode ser considerado para rastreamento pelo Git, apesar de sua extensão estar incluída na regra *.txt.

4. Principais comandos utilizados
touch: cria arquivos vazios.
git status: apresenta o estado atual do repositório.
git add: adiciona arquivos à área de preparação.
git commit: registra alterações no histórico.
git rm --cached: remove arquivos do índice do Git sem apagá-los do diretório de trabalho.
echo: permite escrever regras no arquivo .gitignore.
cat .gitignore: permite consultar as regras configuradas.
5. Conclusão

A atividade permitiu compreender a importância do arquivo .gitignore na organização de um repositório Git. Foi possível observar que as regras de exclusão afetam principalmente arquivos que ainda não são rastreados e que arquivos já registrados no histórico continuam sendo monitorados até que sejam removidos do índice.

Também foi possível compreender o uso de exceções no .gitignore, utilizando a regra !file3.txt, e a diferença entre excluir um arquivo do diretório de trabalho e removê-lo apenas do controle de versão.

Conclui-se que o conhecimento dessas funcionalidades contribui para manter os repositórios organizados e evitar o rastreamento de arquivos desnecessários.

6. Evidências da atividade

As capturas de tela do Git Bash podem ser anexadas a este relatório para demonstrar a execução dos comandos e os resultados obtidos em cada etapa do exercício.

### RELATÓRIO DE ATIVIDADE PRÁTICA — GIT AMEND

1. Objetivo

O objetivo desta atividade foi compreender o funcionamento do comando git commit --amend, utilizado para modificar o último commit realizado em um repositório Git. A atividade também teve como finalidade analisar o histórico de commits e identificar como alterações podem ser incorporadas a um commit existente.

2. Preparação do ambiente

Inicialmente, foi acessado o diretório do exercício e executado o script de configuração:

bash
source setup.sh


Esse procedimento preparou o repositório para a realização das tarefas práticas.

3. Desenvolvimento da atividade
3.1. Verificação do estado do repositório

Foi utilizado o comando:

bash
git status


Esse comando permite verificar a situação atual do repositório, identificando arquivos modificados, arquivos não rastreados e alterações preparadas para commit.

3.2. Análise do histórico de commits

Em seguida, foi executado:

bash
git log -p


Esse comando apresenta o histórico dos commits e as diferenças introduzidas em cada um deles, permitindo analisar quais arquivos foram alterados e quais conteúdos foram adicionados ou removidos.

3.3. Preparação do arquivo bar.txt

A terceira tarefa consistiu em preparar a adição do arquivo bar.txt para inclusão no próximo commit:

bash
git add bar.txt


O comando git add adiciona o arquivo à área de preparação (staging area).

3.4. Alteração do último commit

Após preparar o arquivo, foi utilizado o comando:

bash
git commit --amend


Esse comando permite modificar o commit mais recente, incorporando as alterações preparadas. Ele também permite modificar a mensagem do commit, conforme a necessidade.

3.5. Análise do resultado

Após a execução do comando, o histórico foi consultado novamente:

bash
git log -p


A análise permite observar que o conteúdo preparado foi incorporado ao último commit, em vez de ser necessariamente registrado em um novo commit separado.

3.6. Nova execução do comando git commit --amend

Na última tarefa, foi analisado o comportamento do comando quando executado novamente:

bash
git commit --amend


Essa operação modifica novamente o commit mais recente. Caso não existam novas alterações preparadas, é possível editar ou manter a mensagem do commit. O commit resultante recebe um novo hash, mesmo que o conteúdo final permaneça igual.

4. Principais comandos utilizados
git status: verifica o estado do repositório.
git log -p: apresenta o histórico e as diferenças dos commits.
git add: prepara alterações para serem incluídas em um commit.
git commit --amend: modifica o último commit.
git log --oneline --graph: apresenta o histórico resumido em formato gráfico.
git show: exibe informações e alterações de um commit específico.
5. Conclusão

A atividade permitiu compreender a finalidade do comando git commit --amend e sua utilização para corrigir ou complementar o último commit realizado.

Foi possível estudar a relação entre a área de preparação, o histórico de commits e as alterações registradas no repositório. Também foi observado que modificar um commit altera sua identificação, pois o hash depende do conteúdo e dos metadados do commit.

Conclui-se que o comando git commit --amend é útil para corrigir pequenos erros e complementar o último commit durante o desenvolvimento, devendo ser utilizado com cuidado quando o commit já tiver sido compartilhado com outras pessoas.

6. Evidências da atividade

As capturas de tela do Git Bash podem ser anexadas para demonstrar a execução dos comandos, a preparação de bar.txt e a análise do histórico antes e depois da utilização do comando git commit --amend.

### Relatório – Git Kata: Basic Cleaning
1. Introdução

O objetivo deste exercício foi aprender a utilizar os comandos do Git para identificar e remover arquivos não rastreados pelo repositório, além de compreender como funciona a limpeza de arquivos e diretórios no projeto.

2. Desenvolvimento

Durante a atividade, foram utilizados os seguintes comandos:

source setup.sh: preparação do ambiente para realizar o exercício.
ls -R: listagem dos arquivos e diretórios do projeto.
git clean -n: simulação da limpeza, permitindo visualizar quais arquivos seriam removidos sem excluí-los.
git add src/mylib.c: adição do arquivo à área de staging.
git clean -n -d: simulação da limpeza incluindo diretórios não rastreados.
git clean -f -d: remoção efetiva dos arquivos e diretórios não rastreados.

A atividade demonstrou a importância de verificar quais arquivos serão excluídos antes de executar a limpeza definitiva. Também foi possível observar a diferença entre arquivos rastreados pelo Git e arquivos que ainda não fazem parte do controle de versão.

3. Resultados

O exercício permitiu compreender o funcionamento do comando git clean e suas opções. A opção -n possibilita visualizar previamente o que seria removido, enquanto -f autoriza a exclusão efetiva e -d inclui diretórios não rastreados.

Também foi trabalhado o comando git add, responsável por adicionar arquivos à área de staging, preparando-os para um possível commit.

4. Conclusão

Conclui-se que o exercício foi importante para desenvolver conhecimentos básicos sobre a organização e a limpeza de repositórios Git. O uso correto dos comandos permite manter o ambiente de trabalho organizado e evitar a exclusão acidental de arquivos importantes. Recomenda-se sempre utilizar a simulação com git clean -n antes de realizar uma limpeza definitiva.


## Semana 4 — 21/09 a 27/09

### O que fiz
-
# Relato da Atividade — Git e Branches

Nesta atividade, trabalhei na prática com o conceito de **branches no Git**, utilizando comandos como `git branch`, `git switch`, `git add`, `git commit`, `git log --oneline --graph` e `git diff`.

O objetivo principal foi entender como diferentes branches podem seguir caminhos independentes dentro do mesmo projeto, mantendo seus próprios commits e alterações.

Durante a atividade, criei uma nova branch chamada `mybranch`, alternei entre ela e a `master` e observei como o conteúdo do diretório de trabalho mudava de acordo com a branch selecionada. Também criei arquivos diferentes em cada branch e realizei commits para visualizar, por meio do histórico do Git, como cada branch poderia possuir alterações que ainda não estavam presentes na outra.

Considero que tive uma certa facilidade para realizar os exercícios, principalmente depois de compreender a função de cada comando. No início, precisei de algumas orientações para entender melhor a diferença entre criar uma branch e mudar para ela, além de interpretar o resultado dos comandos `git log` e `git diff`. Depois que essa lógica ficou clara, consegui acompanhar o passo a passo e executar as atividades com mais segurança.

A atividade foi importante para reforçar meu conhecimento sobre controle de versão e organização de projetos, principalmente sobre como o Git permite trabalhar em diferentes versões de um projeto sem misturar imediatamente as alterações. Também consegui compreender melhor, na prática, a relação entre branches, commits e o histórico do projeto.


# Relato da Atividade — Git e Branches: Feature e Merge

Nesta atividade, trabalhei novamente com o Git, desta vez utilizando branches de funcionalidade e realizando a integração das alterações por meio do comando `git merge`.

O objetivo principal foi compreender, na prática, como uma branch pode ser criada para desenvolver uma funcionalidade separadamente e, depois que o desenvolvimento é concluído, como suas alterações podem ser incorporadas à branch `master`.

## Desenvolvimento da atividade

Primeiramente, criei uma nova branch chamada `feature/uppercase` utilizando o comando:

```bash

git branch feature/uppercase Em seguida, alterei para essa branch com:

git switch feature/uppercase

Depois verifiquei o estado do repositório utilizando:

git status

A branch estava limpa, sem alterações pendentes.

Na sequência, editei o arquivo greeting.txt para adicionar uma saudação em letras maiúsculas. Depois, adicionei o arquivo à área de preparação e realizei um commit:

git add greeting.txt
git commit -m "Adiciona saudação em maiúsculas"

Após o commit, utilizei:

git branch

para verificar as branches existentes e:

git log --oneline --graph --all

para visualizar o histórico de commits e compreender a relação entre as branches.

Depois voltei para a branch master utilizando:

git switch master

Ao tentar visualizar o arquivo greeting.txt com:

cat greeting.txt

foi possível perceber que o arquivo ainda não estava disponível na master. Isso mostrou, na prática, que as alterações realizadas na feature/uppercase ainda não faziam parte da master.

Também utilizei:

git diff feature/uppercase master

para comparar as duas branches. O comando mostrou diferenças entre os arquivos presentes em cada uma delas, incluindo file1.txt, file2.txt e greeting.txt.

Por fim, realizei a integração da branch de funcionalidade com a master utilizando:

git merge feature/uppercase

O Git confirmou que o merge foi realizado com sucesso utilizando a estratégia ort.

Após a integração, o arquivo greeting.txt passou a fazer parte da master. Depois de concluir o merge, a branch de funcionalidade foi excluída com:

git branch -d feature/uppercase


## Semana 5 — 28/09 a 04/10

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 6 — 05/10 a 11/10
*(06/10: feriado — Aniversário de Monte Carmelo)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 7 — 12/10 a 18/10
*(12/10: feriado — N.Sra. Aparecida | 15/10: reposição de segunda-feira)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 8 — 19/10 a 25/10
*(19-24/10: TechWeek, WTDCC, TechNoMonte — possível data de prova nesta semana)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 9 — 26/10 a 01/11
*(28/10: feriado — Dia do Servidor)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 10 — 02/11 a 08/11
*(02/11: feriado — Finados)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 11 — 09/11 a 15/11
*(14/11: reposição de segunda-feira, sábado)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 12 — 16/11 a 22/11
*(20/11: feriado — Consciência Negra)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 13 — 23/11 a 29/11

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 14 — 30/11 a 06/12

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 15 — 07/12 a 13/12

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

## Semana 16 — 14/12 a 19/12
*(09/12: prova 2 prevista | 19/12: fim do semestre)*

### O que fiz
-

### O que ficou pendente
-

### O que impediu
-

### O que farei na sequência
-

---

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
