package br.ufu.bingo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Caller testado isoladamente; Card entra como dublê Mockito. */
@ExtendWith(MockitoExtension.class)
class BingoCallerTest {

    @Mock
    Card cardVencedor;

    @Test
    void sorteiaSemRepetirEMantemHistorico() {
        BingoCaller caller = new BingoCaller(new Random(7));
        for (int i = 0; i < 75; i++) caller.callNext();
        assertEquals(75, caller.history().size());
        assertEquals(75, new HashSet<>(caller.history()).size());
        assertTrue(caller.history().stream().allMatch(n -> n >= 1 && n <= 75));
    }

    @Test
    void historicoSegueOrdemDoSorteio() {
        BingoCaller caller = new BingoCaller(new Random(7));
        int primeiro = caller.callNext();
        int segundo = caller.callNext();
        assertEquals(List.of(primeiro, segundo), caller.history());
    }

    @Test
    void aposEsgotarNumerosLancaExcecao() {
        BingoCaller caller = new BingoCaller(new Random(7));
        for (int i = 0; i < 75; i++) caller.callNext();
        assertThrows(IllegalStateException.class, caller::callNext);
    }

    @Test
    void anunciaVencedoresUsandoDubleDeCard() {
        when(cardVencedor.player()).thenReturn("Isabelle");
        BingoCaller caller = new BingoCaller(new Random(7));
        caller.announceWinners(List.of(cardVencedor));
        assertEquals(List.of(cardVencedor), caller.announcedWinners());
        verify(cardVencedor).player();
    }
}
