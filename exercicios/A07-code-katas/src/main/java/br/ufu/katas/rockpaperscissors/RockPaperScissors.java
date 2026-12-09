package br.ufu.katas.rockpaperscissors;
public class RockPaperScissors {
 public enum Move { ROCK, PAPER, SCISSORS;
  public boolean beats(Move other){
   return (this==ROCK&&other==SCISSORS)||(this==PAPER&&other==ROCK)||(this==SCISSORS&&other==PAPER);
  }
 }
 public enum Result { PLAYER1_WINS, PLAYER2_WINS, DRAW }
 public Result play(Move p1, Move p2){
  if(p1==null||p2==null) throw new IllegalArgumentException("Jogada não pode ser nula");
  if(p1==p2) return Result.DRAW;
  return p1.beats(p2)?Result.PLAYER1_WINS:Result.PLAYER2_WINS;
 }
}
