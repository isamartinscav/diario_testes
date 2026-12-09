package br.ufu.tms.a09.velha;
public class JogoDaVelha {
 public enum Estado{EM_ANDAMENTO,VITORIA_X,VITORIA_O,EMPATE}
 private final char[][] t=new char[3][3];
 private char atual='X'; private int jogadas=0; private Estado estado=Estado.EM_ANDAMENTO;
 public JogoDaVelha(){for(int i=0;i<3;i++)for(int j=0;j<3;j++)t[i][j]=' ';}
 public char jogadorAtual(){return atual;}
 public Estado estado(){return estado;}
 public char celula(int l,int c){validarPosicao(l,c);return t[l][c];}
 public void jogar(int l,int c){
  validarPosicao(l,c);
  if(estado!=Estado.EM_ANDAMENTO)throw new IllegalStateException("Jogo já terminou: "+estado);
  if(t[l][c]!=' ')throw new IllegalArgumentException("Posição ocupada: "+l+","+c);
  t[l][c]=atual;jogadas++;
  if(venceu(atual))estado=(atual=='X'?Estado.VITORIA_X:Estado.VITORIA_O);
  else if(jogadas==9)estado=Estado.EMPATE;
  else atual=(atual=='X'?'O':'X');
 }
 private void validarPosicao(int l,int c){if(l<0||l>2||c<0||c>2)throw new IllegalArgumentException("Posição fora do tabuleiro: "+l+","+c);}
 private boolean venceu(char s){
  for(int i=0;i<3;i++){
   if(t[i][0]==s&&t[i][1]==s&&t[i][2]==s)return true;
   if(t[0][i]==s&&t[1][i]==s&&t[2][i]==s)return true;
  }
  return (t[0][0]==s&&t[1][1]==s&&t[2][2]==s)||(t[0][2]==s&&t[1][1]==s&&t[2][0]==s);
 }
}
