package br.ufu.bingo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Bingo testado isoladamente: Caller e Card são dublês Mockito,
 * então nenhuma implementação real dos outros componentes é usada.
 */
@ExtendWith(MockitoExtension.class)
class BingoGameTest {

    @Mock
    Caller caller;

    @Mock
    Card card1;

    @Mock
    Card card2;

    @Test
    void rodadaPedeNumeroAoCallerEMarcaEmTodosOsCartoes() {
        when(caller.callNext()).thenReturn(42);
        BingoGame game = new BingoGame(caller);
        game.addCard(card1);
        game.addCard(card2);

        List<Card> vencedores = game.playRound();

        assertTrue(vencedores.isEmpty());
        assertFalse(game.hasWinner());
        verify(caller).callNext();
        verify(card1).mark(42);
        verify(card2).mark(42);
        verify(caller, never()).announceWinners(anyList());
    }

    @Test
    void quandoCartaoFechaBingoCallerAnunciaVencedor() {
        when(caller.callNext()).thenReturn(7);
        when(card1.hasBingo()).thenReturn(true);
        when(card2.hasBingo()).thenReturn(false);
        BingoGame game = new BingoGame(caller);
        game.addCard(card1);
        game.addCard(card2);

        List<Card> vencedores = game.playRound();

        assertEquals(List.of(card1), vencedores);
        assertTrue(game.hasWinner());
        assertEquals(List.of(card1), game.winners());
        verify(caller).announceWinners(List.of(card1));
    }

    @Test
    void vencedorNaoEhAnunciadoDuasVezes() {
        when(caller.callNext()).thenReturn(7, 8);
        when(card1.hasBingo()).thenReturn(true);
        BingoGame game = new BingoGame(caller);
        game.addCard(card1);

        game.playRound();
        List<Card> segundaRodada = game.playRound();

        assertTrue(segundaRodada.isEmpty());
        verify(caller, times(1)).announceWinners(anyList());
        verify(card1, times(2)).mark(anyInt()); // argument matcher
    }

    @Test
    void excecaoDoCallerPropaga() {
        when(caller.callNext()).thenThrow(new IllegalStateException("sem números"));
        BingoGame game = new BingoGame(caller);
        game.addCard(card1);
        assertThrows(IllegalStateException.class, game::playRound);
        verify(card1, never()).mark(anyInt());
    }
}
