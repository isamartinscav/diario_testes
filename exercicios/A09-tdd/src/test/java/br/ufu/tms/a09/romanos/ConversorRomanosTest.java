package br.ufu.tms.a09.romanos;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
class ConversorRomanosTest{
 ConversorRomanos c=new ConversorRomanos();
 @ParameterizedTest @CsvSource({"1,I","4,IV","9,IX","40,XL","90,XC","159,CLIX","400,CD","900,CM","2024,MMXXIV","3999,MMMCMXCIX"})
 void arabicoParaRomano(int n,String r){assertEquals(r,c.paraRomano(n));}
 @ParameterizedTest @CsvSource({"I,1","V,5","XL,40","MMX,2010","MMXXIV,2024"})
 void romanoParaArabico(String r,int n){assertEquals(n,c.paraArabico(r));}
 @Test void idaEVolta(){for(int n=1;n<=3999;n+=37)assertEquals(n,c.paraArabico(c.paraRomano(n)));}
 @ParameterizedTest @ValueSource(strings={"XLAC","IIII","VX","IC","","ABC","MMMM"})
 void romanosInvalidos(String r){assertThrows(IllegalArgumentException.class,()->c.paraArabico(r));}
 @ParameterizedTest @ValueSource(ints={0,-1,4000})
 void arabicosInvalidos(int n){assertThrows(IllegalArgumentException.class,()->c.paraRomano(n));}
}
