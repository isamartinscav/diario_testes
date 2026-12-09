package br.ufu.bingo;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/** Card testado isoladamente (sem depender de Caller nem de Bingo). */
class BingoCardTest {

    private BingoCard card() {
        return new BingoCard("Isabelle", new int[][]{
                {1, 16, 31, 46, 61},
                {2, 17, 32, 47, 62},
                {3, 18, 0, 48, 63},
                {4, 19, 34, 49, 64},
                {5, 20, 35, 50, 65},
        });
    }

    @Test
    void marcarNumeroPresenteRetornaSucessoEAtualizaEstado() {
        BingoCard card = card();
        assertTrue(card.mark(31));
        assertTrue(card.markedState()[0][2]);
    }

    @Test
    void marcarNumeroAusenteRetornaFalha() {
        assertFalse(card().mark(75));
    }

    @Test
    void centroComecaMarcado() {
        assertTrue(card().markedState()[2][2]);
    }

    @Test
    void semLinhaCompletaNaoTemBingo() {
        BingoCard card = card();
        card.mark(1); card.mark(16); card.mark(31); card.mark(46);
        assertFalse(card.hasBingo());
    }

    @Test
    void linhaCompletaGeraBingo() {
        BingoCard card = card();
        for (int n : new int[]{1, 16, 31, 46, 61}) card.mark(n);
        assertTrue(card.hasBingo());
    }

    @Test
    void colunaCompletaGeraBingo() {
        BingoCard card = card();
        for (int n : new int[]{1, 2, 3, 4, 5}) card.mark(n);
        assertTrue(card.hasBingo());
    }

    @Test
    void diagonalComCentroLivreGeraBingo() {
        BingoCard card = card();
        for (int n : new int[]{1, 17, 49, 65}) card.mark(n); // centro já marcado
        assertTrue(card.hasBingo());
    }

    @Test
    void cartaoAleatorioRespeitaFaixasBingo() {
        BingoCard card = BingoCard.random("Ana", new Random(42));
        int[][] n = card.numbers();
        for (int col = 0; col < 5; col++) {
            for (int row = 0; row < 5; row++) {
                if (row == 2 && col == 2) continue;
                assertTrue(n[row][col] >= col * 15 + 1 && n[row][col] <= col * 15 + 15);
            }
        }
    }
}
