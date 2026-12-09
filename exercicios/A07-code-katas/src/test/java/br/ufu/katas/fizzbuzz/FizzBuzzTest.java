package br.ufu.katas.fizzbuzz;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class FizzBuzzTest {
 FizzBuzz f=new FizzBuzz();
 @ParameterizedTest @CsvSource({"1,1","2,2","3,Fizz","5,Buzz","6,Fizz","10,Buzz","15,FizzBuzz","30,FizzBuzz","98,98","99,Fizz","100,Buzz"})
 void values(int n,String expected){ assertEquals(expected,f.fizzBuzz(n)); }
 @Test void sequence(){ assertEquals(List.of("1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"),f.sequence(1,15)); }
 @ParameterizedTest @ValueSource(ints={0,-3}) void invalid(int n){ assertThrows(IllegalArgumentException.class,()->f.fizzBuzz(n)); }
 @Test void invalidRange(){ assertThrows(IllegalArgumentException.class,()->f.sequence(10,1)); assertThrows(IllegalArgumentException.class,()->f.sequence(0,10)); }
}
