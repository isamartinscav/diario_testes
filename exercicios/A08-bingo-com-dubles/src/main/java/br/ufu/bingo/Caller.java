package br.ufu.bingo;

import java.util.List;

/**
 * Anunciador (responsabilidade do slide A08): gera os números de cada
 * rodada, mantém o histórico dos já chamados e anuncia os vencedores.
 */
public interface Caller {
    /** Sorteia e anuncia o próximo número (sem repetir). */
    int callNext();

    /** Histórico dos números já chamados, na ordem do sorteio. */
    List<Integer> history();

    /** Anuncia os cartões vencedores. */
    void announceWinners(List<Card> winners);
}
