package br.ufu.katas.bingo;
import java.util.*;
/** Bingo 75 bolas: B=1-15, I=16-30, N=31-45, G=46-60, O=61-75. */
public class Bingo {
 public record BingoNumber(char letter,int number){
  public BingoNumber{
   if(number<1||number>75) throw new IllegalArgumentException("Número fora de 1-75: "+number);
   if(letter!=letterFor(number)) throw new IllegalArgumentException("Letra "+letter+" não corresponde ao número "+number);
  }
  public static char letterFor(int n){
   if(n<1||n>75) throw new IllegalArgumentException("Número fora de 1-75: "+n);
   return "BINGO".charAt((n-1)/15);
  }
  public static BingoNumber of(int n){ return new BingoNumber(letterFor(n),n); }
  @Override public String toString(){ return ""+letter+number; }
 }
 /** Sorteador sem repetição. */
 public static class Caller {
  private final List<Integer> remaining=new ArrayList<>();
  private final Random random;
  public Caller(long seed){ random=new Random(seed); for(int i=1;i<=75;i++) remaining.add(i); }
  public BingoNumber draw(){
   if(remaining.isEmpty()) throw new IllegalStateException("Todas as 75 bolas já foram sorteadas");
   return BingoNumber.of(remaining.remove(random.nextInt(remaining.size())));
  }
  public int remaining(){ return remaining.size(); }
 }
 /** Cartela 5x5 (centro livre = 0). */
 public static class Card {
  private final int[][] grid; private final boolean[][] marked=new boolean[5][5];
  public Card(int[][] grid){
   if(grid==null||grid.length!=5) throw new IllegalArgumentException("Cartela deve ser 5x5");
   this.grid=new int[5][5]; Set<Integer> seen=new HashSet<>();
   for(int r=0;r<5;r++){
    if(grid[r]==null||grid[r].length!=5) throw new IllegalArgumentException("Cartela deve ser 5x5");
    for(int c=0;c<5;c++){
     int v=grid[r][c];
     if(r==2&&c==2){ if(v!=0) throw new IllegalArgumentException("Centro deve ser livre (0)"); }
     else {
      if(v<c*15+1||v>c*15+15) throw new IllegalArgumentException("Número "+v+" fora da coluna "+"BINGO".charAt(c));
      if(!seen.add(v)) throw new IllegalArgumentException("Número repetido na cartela: "+v);
     }
     this.grid[r][c]=v;
    }
   }
   marked[2][2]=true;
  }
  public boolean mark(int number){
   for(int r=0;r<5;r++) for(int c=0;c<5;c++)
    if(grid[r][c]==number){ marked[r][c]=true; return true; }
   return false;
  }
  public boolean hasBingo(){
   for(int i=0;i<5;i++){
    boolean row=true,col=true;
    for(int j=0;j<5;j++){ row&=marked[i][j]; col&=marked[j][i]; }
    if(row||col) return true;
   }
   boolean d1=true,d2=true;
   for(int i=0;i<5;i++){ d1&=marked[i][i]; d2&=marked[i][4-i]; }
   return d1||d2;
  }
 }
}
