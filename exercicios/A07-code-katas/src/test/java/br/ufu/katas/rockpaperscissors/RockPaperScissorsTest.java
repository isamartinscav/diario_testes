package br.ufu.katas.rockpaperscissors;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import br.ufu.katas.rockpaperscissors.RockPaperScissors.*;
class RockPaperScissorsTest {
 RockPaperScissors g=new RockPaperScissors();
 @Test void rockBeatsScissors(){ assertEquals(Result.PLAYER1_WINS,g.play(Move.ROCK,Move.SCISSORS)); assertEquals(Result.PLAYER2_WINS,g.play(Move.SCISSORS,Move.ROCK)); }
 @Test void paperBeatsRock(){ assertEquals(Result.PLAYER1_WINS,g.play(Move.PAPER,Move.ROCK)); assertEquals(Result.PLAYER2_WINS,g.play(Move.ROCK,Move.PAPER)); }
 @Test void scissorsBeatsPaper(){ assertEquals(Result.PLAYER1_WINS,g.play(Move.SCISSORS,Move.PAPER)); assertEquals(Result.PLAYER2_WINS,g.play(Move.PAPER,Move.SCISSORS)); }
 @Test void draws(){ for(Move m:Move.values()) assertEquals(Result.DRAW,g.play(m,m)); }
 @Test void nullMove(){ assertThrows(IllegalArgumentException.class,()->g.play(null,Move.ROCK)); assertThrows(IllegalArgumentException.class,()->g.play(Move.ROCK,null)); }
}
