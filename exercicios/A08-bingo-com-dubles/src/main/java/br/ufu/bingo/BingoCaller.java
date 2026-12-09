package br.ufu.bingo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Sorteia números de 1 a 75 sem repetição, guarda o histórico e anuncia vencedores. */
public class BingoCaller implements Caller {
    private final List<Integer> remaining = new ArrayList<>();
    private final List<Integer> history = new ArrayList<>();
    private final List<Card> announced = new ArrayList<>();

    public BingoCaller(Random random) {
        for (int n = 1; n <= 75; n++) remaining.add(n);
        Collections.shuffle(remaining, random);
    }

    @Override
    public int callNext() {
        if (remaining.isEmpty()) throw new IllegalStateException("todos os números já foram chamados");
        int number = remaining.remove(0);
        history.add(number);
        return number;
    }

    @Override
    public List<Integer> history() {
        return List.copyOf(history);
    }

    @Override
    public void announceWinners(List<Card> winners) {
        announced.addAll(winners);
        for (Card winner : winners) {
            System.out.println("BINGO! Vencedor: " + winner.player());
        }
    }

    /** Vencedores já anunciados (para conferência/testes). */
    public List<Card> announcedWinners() {
        return List.copyOf(announced);
    }
}
