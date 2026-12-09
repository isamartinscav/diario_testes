package br.ufu.bingo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Cartão 5x5 clássico: colunas B(1-15) I(16-30) N(31-45) G(46-60) O(61-75), centro livre. */
public class BingoCard implements Card {
    public static final int SIZE = 5;

    private final String player;
    private final int[][] numbers;
    private final boolean[][] marked = new boolean[SIZE][SIZE];

    /** Construtor determinístico (útil para testes e cartões pré-montados). */
    public BingoCard(String player, int[][] numbers) {
        if (numbers.length != SIZE) throw new IllegalArgumentException("cartão deve ter 5 linhas");
        for (int[] row : numbers) {
            if (row.length != SIZE) throw new IllegalArgumentException("cartão deve ter 5 colunas");
        }
        this.player = player;
        this.numbers = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) this.numbers[r] = numbers[r].clone();
        marked[2][2] = true; // casa livre
    }

    /** Cartão aleatório válido nas faixas B-I-N-G-O. */
    public static BingoCard random(String player, Random random) {
        int[][] grid = new int[SIZE][SIZE];
        for (int col = 0; col < SIZE; col++) {
            List<Integer> pool = new ArrayList<>();
            for (int n = col * 15 + 1; n <= col * 15 + 15; n++) pool.add(n);
            Collections.shuffle(pool, random);
            for (int row = 0; row < SIZE; row++) grid[row][col] = pool.get(row);
        }
        grid[2][2] = 0; // centro livre
        return new BingoCard(player, grid);
    }

    @Override
    public boolean mark(int number) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (numbers[r][c] == number) {
                    marked[r][c] = true;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean hasBingo() {
        for (int i = 0; i < SIZE; i++) {
            if (completeRow(i) || completeColumn(i)) return true;
        }
        boolean diag1 = true, diag2 = true;
        for (int i = 0; i < SIZE; i++) {
            diag1 &= marked[i][i];
            diag2 &= marked[i][SIZE - 1 - i];
        }
        return diag1 || diag2;
    }

    private boolean completeRow(int r) {
        for (int c = 0; c < SIZE; c++) if (!marked[r][c]) return false;
        return true;
    }

    private boolean completeColumn(int c) {
        for (int r = 0; r < SIZE; r++) if (!marked[r][c]) return false;
        return true;
    }

    @Override
    public boolean[][] markedState() {
        boolean[][] copy = new boolean[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) copy[r] = marked[r].clone();
        return copy;
    }

    @Override
    public int[][] numbers() {
        int[][] copy = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++) copy[r] = numbers[r].clone();
        return copy;
    }

    @Override
    public String player() {
        return player;
    }
}
