package br.ufu.bingo;

import java.util.ArrayList;
import java.util.List;

/**
 * Coordena o jogo usando apenas as interfaces Card e Caller —
 * por isso pode ser testado isoladamente com dublês Mockito dos dois.
 */
public class BingoGame implements Bingo {
    private final Caller caller;
    private final List<Card> cards = new ArrayList<>();
    private final List<Card> winners = new ArrayList<>();

    public BingoGame(Caller caller) {
        this.caller = caller;
    }

    @Override
    public void addCard(Card card) {
        cards.add(card);
    }

    @Override
    public List<Card> playRound() {
        int number = caller.callNext();
        List<Card> roundWinners = new ArrayList<>();
        for (Card card : cards) {
            card.mark(number);
            if (card.hasBingo() && !winners.contains(card)) {
                winners.add(card);
                roundWinners.add(card);
            }
        }
        if (!roundWinners.isEmpty()) {
            caller.announceWinners(roundWinners);
        }
        return roundWinners;
    }

    @Override
    public boolean hasWinner() {
        return !winners.isEmpty();
    }

    @Override
    public List<Card> winners() {
        return List.copyOf(winners);
    }

    @Override
    public List<Card> cards() {
        return List.copyOf(cards);
    }
}
