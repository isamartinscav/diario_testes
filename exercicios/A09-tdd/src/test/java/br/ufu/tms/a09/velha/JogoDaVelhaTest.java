package br.ufu.tms.a09.velha;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import br.ufu.tms.a09.velha.JogoDaVelha.Estado;
class JogoDaVelhaTest{
 @Test void inicioEAlternancia(){JogoDaVelha j=new JogoDaVelha();
  assertEquals(Estado.EM_ANDAMENTO,j.estado());assertEquals('X',j.jogadorAtual());
  j.jogar(0,0);assertEquals('X',j.celula(0,0));assertEquals('O',j.jogadorAtual());
  j.jogar(1,1);assertEquals('O',j.celula(1,1));assertEquals('X',j.jogadorAtual());}
 @Test void vitoriaHorizontal(){JogoDaVelha j=new JogoDaVelha();
  j.jogar(0,0);j.jogar(1,0);j.jogar(0,1);j.jogar(1,1);j.jogar(0,2);
  assertEquals(Estado.VITORIA_X,j.estado());}
 @Test void vitoriaVerticalEODiagonal(){JogoDaVelha j=new JogoDaVelha();
  j.jogar(0,0);j.jogar(0,2);j.jogar(1,0);j.jogar(1,1);j.jogar(2,1);j.jogar(2,0);
  assertEquals(Estado.VITORIA_O,j.estado());}
 @Test void empate(){JogoDaVelha j=new JogoDaVelha();
  int[][] m={{0,0},{0,1},{0,2},{1,1},{1,0},{1,2},{2,1},{2,0},{2,2}};
  for(int[] p:m)j.jogar(p[0],p[1]);
  assertEquals(Estado.EMPATE,j.estado());}
 @Test void invalidos(){JogoDaVelha j=new JogoDaVelha();j.jogar(0,0);
  assertThrows(IllegalArgumentException.class,()->j.jogar(0,0));
  assertThrows(IllegalArgumentException.class,()->j.jogar(-1,0));
  assertThrows(IllegalArgumentException.class,()->j.jogar(0,3));}
 @Test void naoJogaAposFim(){JogoDaVelha j=new JogoDaVelha();
  j.jogar(0,0);j.jogar(1,0);j.jogar(0,1);j.jogar(1,1);j.jogar(0,2);
  assertThrows(IllegalStateException.class,()->j.jogar(2,2));}
}
