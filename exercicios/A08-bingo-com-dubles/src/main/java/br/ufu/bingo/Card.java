package br.ufu.bingo;

/**
 * Cartão de um participante (responsabilidade do slide A08):
 * é atualizado conforme os números sorteados, responde se uma jogada
 * gerou sucesso/falha na marcação e apresenta o estado das posições.
 */
public interface Card {
    /** Marca o número no cartão. Retorna true se ele estava no cartão. */
    boolean mark(int number);

    /** True se alguma linha, coluna ou diagonal está completa. */
    boolean hasBingo();

    /** Estado corrente das posições: true = marcada. */
    boolean[][] markedState();

    /** Números do cartão (0 na casa livre central). */
    int[][] numbers();

    /** Nome/identificação do participante dono do cartão. */
    String player();
}
