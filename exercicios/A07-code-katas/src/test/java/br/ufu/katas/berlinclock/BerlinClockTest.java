package br.ufu.katas.berlinclock;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class BerlinClockTest {
 BerlinClock c=new BerlinClock();
 @Test void midnight(){ assertEquals(List.of("Y","OOOO","OOOO","OOOOOOOOOOO","OOOO"),c.convert("00:00:00")); }
 @Test void example(){ assertEquals(List.of("O","RROO","RRRO","YYROOOOOOOO","YYOO"),c.convert("13:17:01")); }
 @Test void endOfDay(){ assertEquals(List.of("Y","RRRR","RRRR","OOOOOOOOOOO","OOOO"),c.convert("24:00:00")); }
 @Test void quarterHours(){ assertEquals("YYROOOOOOOO",c.convert("00:15:00").get(3)); assertEquals("YYRYYRYYROO",c.convert("00:45:00").get(3)); }
 @ParameterizedTest @ValueSource(strings={"25:00:00","12:60:00","12:00:60","24:00:01","abc","12:00","-1:00:00"})
 void invalid(String t){ assertThrows(IllegalArgumentException.class,()->c.convert(t)); }
 @Test void nullTime(){ assertThrows(IllegalArgumentException.class,()->c.convert(null)); }
}
