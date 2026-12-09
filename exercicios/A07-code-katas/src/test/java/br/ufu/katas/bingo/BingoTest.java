package br.ufu.katas.bingo;
import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import br.ufu.katas.bingo.Bingo.*;
class BingoTest {
 @Test void letters(){ assertEquals("B1",BingoNumber.of(1).toString()); assertEquals("I16",BingoNumber.of(16).toString()); assertEquals("N31",BingoNumber.of(31).toString()); assertEquals("G60",BingoNumber.of(60).toString()); assertEquals("O75",BingoNumber.of(75).toString()); }
 @Test void invalidNumber(){ assertThrows(IllegalArgumentException.class,()->BingoNumber.of(0)); assertThrows(IllegalArgumentException.class,()->BingoNumber.of(76)); assertThrows(IllegalArgumentException.class,()->new BingoNumber('B',20)); }
 @Test void callerDrawsWithoutRepetition(){
  Caller c=new Caller(42); Set<Integer> drawn=new HashSet<>();
  for(int i=0;i<75;i++) assertTrue(drawn.add(c.draw().number()));
  assertEquals(0,c.remaining());
  assertThrows(IllegalStateException.class,c::draw);
 }
 int[][] grid={{1,16,31,46,61},{2,17,32,47,62},{3,18,0,48,63},{4,19,33,49,64},{5,20,34,50,65}};
 @Test void rowBingo(){ Card card=new Card(grid); for(int n:new int[]{1,16,31,46}){card.mark(n); assertFalse(card.hasBingo());} card.mark(61); assertTrue(card.hasBingo()); }
 @Test void columnBingo(){ Card card=new Card(grid); for(int n:new int[]{1,2,3,4,5}) card.mark(n); assertTrue(card.hasBingo()); }
 @Test void diagonalBingo(){ Card card=new Card(grid); for(int n:new int[]{1,17,49,65}) card.mark(n); assertTrue(card.hasBingo()); }
 @Test void markAbsentNumber(){ Card card=new Card(grid); assertFalse(card.mark(15)); assertFalse(card.hasBingo()); }
 @Test void invalidCard(){ assertThrows(IllegalArgumentException.class,()->new Card(new int[4][5]));
  int[][] wrong=new int[5][5]; for(int[] r:grid) System.arraycopy(r,0,wrong[Arrays.asList(grid).indexOf(r)],0,5); wrong[0][0]=16;
  assertThrows(IllegalArgumentException.class,()->new Card(wrong)); }
}
