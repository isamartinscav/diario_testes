package br.ufu.bingo.exemplos;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Réplica dos exemplos clássicos do Mockito
 * ("A Unit Testing Practitioner's Guide to Everyday Mockito"):
 * mock, stub, verify, argument matchers e exceções.
 */
class ExemplosMockitoTest {

    @Test
    void mockEStub() {
        // mock creation
        List<String> mockedList = mock(List.class);

        // stubbing
        when(mockedList.get(0)).thenReturn("first");
        when(mockedList.get(1)).thenThrow(new RuntimeException());

        assertEquals("first", mockedList.get(0));
        assertThrows(RuntimeException.class, () -> mockedList.get(1));
        assertNull(mockedList.get(999)); // sem stub -> valor padrão
    }

    @Test
    void verificarChamadas() {
        List<String> mockedList = mock(List.class);
        mockedList.add("one");
        mockedList.clear();

        verify(mockedList).add("one");
        verify(mockedList).clear();
        verify(mockedList, never()).add("two");
        verify(mockedList, times(1)).add("one");
    }

    @Test
    void argumentMatchers() {
        List<String> mockedList = mock(List.class);
        when(mockedList.get(anyInt())).thenReturn("element");
        assertEquals("element", mockedList.get(999));

        mockedList.add("one");
        verify(mockedList).add(eq("one"));
        verify(mockedList).add(anyString());
    }

    @Test
    void stubComExcecaoEmMetodoVoid() {
        List<String> mockedList = mock(List.class);
        doThrow(new RuntimeException()).when(mockedList).clear();
        assertThrows(RuntimeException.class, mockedList::clear);
    }

    @Test
    void stubbingConsecutivo() {
        List<String> mockedList = mock(List.class);
        when(mockedList.get(0)).thenReturn("first", "second");
        assertEquals("first", mockedList.get(0));
        assertEquals("second", mockedList.get(0));
    }

    @Test
    void argumentCaptor() {
        List<String> mockedList = mock(List.class);
        mockedList.add("captured");
        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        verify(mockedList).add(captor.capture());
        assertEquals("captured", captor.getValue());
    }

    @Test
    void spyEmListaReal() {
        List<String> list = new LinkedList<>();
        List<String> spy = spy(list);
        when(spy.size()).thenReturn(100);
        spy.add("one");
        spy.add("two");
        assertEquals("one", spy.get(0)); // método real
        assertEquals(100, spy.size());   // método stubado
        verify(spy).add("one");
    }
}
