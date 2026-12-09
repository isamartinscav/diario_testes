package br.ufu.katas.romannumerals;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
class RomanNumeralsTest {
 RomanNumerals r=new RomanNumerals();
 @ParameterizedTest @CsvSource({"1,I","4,IV","9,IX","40,XL","90,XC","400,CD","900,CM","1994,MCMXCIV","2026,MMXXVI","3999,MMMCMXCIX"})
 void toRoman(int n,String expected){ assertEquals(expected,r.toRoman(n)); }
 @ParameterizedTest @CsvSource({"I,1","IV,4","IX,9","XLII,42","MCMXCIV,1994","MMXXVI,2026"})
 void fromRoman(String roman,int expected){ assertEquals(expected,r.fromRoman(roman)); }
 @Test void roundTrip(){ for(int n=1;n<=3999;n++) assertEquals(n,r.fromRoman(r.toRoman(n))); }
 @ParameterizedTest @ValueSource(ints={0,-1,4000}) void invalidNumber(int n){ assertThrows(IllegalArgumentException.class,()->r.toRoman(n)); }
 @ParameterizedTest @ValueSource(strings={"","IIII","VX","IC","ABC","MMMM"}) void invalidRoman(String s){ assertThrows(IllegalArgumentException.class,()->r.fromRoman(s)); }
 @Test void nullRoman(){ assertThrows(IllegalArgumentException.class,()->r.fromRoman(null)); }
}
