package br.ufu.bingo;

import java.util.List;

/**
 * Coordenador do jogo (responsabilidade do slide A08): inicializa os
 * cartões, solicita os números ao Caller e verifica vencedores a cada chamada.
 */
public interface Bingo {
    void addCard(Card card);

    /** Uma rodada: pede um número ao Caller, marca nos cartões e retorna os vencedores (pode ser vazio). */
    List<Card> playRound();

    boolean hasWinner();

    List<Card> winners();

    List<Card> cards();
}
