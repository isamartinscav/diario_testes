package br.ufu.tms.a09.katas;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class KatasTest{
 StringCalculator sc=new StringCalculator();
 @ParameterizedTest @CsvSource({"'',0","'1',1","'1,2',3","'1,2,3,4',10"})
 void somaBasica(String s,int esperado){assertEquals(esperado,sc.add(s));}
 @Test void somaDelimitadores(){assertEquals(6,sc.add("1\n2,3"));
  assertEquals(3,sc.add("//;\n1;2"));
  assertEquals(6,sc.add("//[***]\n1***2***3"));
  assertEquals(6,sc.add("//[*][%]\n1*2%3"));}
 @Test void somaNegativosEMaiorQueMil(){
  IllegalArgumentException e=assertThrows(IllegalArgumentException.class,()->sc.add("1,-2,-3"));
  assertTrue(e.getMessage().contains("-2"));assertTrue(e.getMessage().contains("-3"));
  assertEquals(2,sc.add("2,1001"));assertEquals(1002,sc.add("2,1000"));}
 @ParameterizedTest @ValueSource(ints={2024,2000,1600}) void bissextos(int a){assertTrue(new LeapYear().isLeapYear(a));}
 @ParameterizedTest @ValueSource(ints={2023,1900,2100}) void naoBissextos(int a){assertFalse(new LeapYear().isLeapYear(a));}
 @Test void fatores(){PrimeFactors pf=new PrimeFactors();
  assertEquals(List.of(),pf.generate(1));assertEquals(List.of(2),pf.generate(2));
  assertEquals(List.of(2,2,3),pf.generate(12));assertEquals(List.of(3,3,3,5),pf.generate(135));
  assertEquals(List.of(101),pf.generate(101));
  assertThrows(IllegalArgumentException.class,()->pf.generate(0));}
}
