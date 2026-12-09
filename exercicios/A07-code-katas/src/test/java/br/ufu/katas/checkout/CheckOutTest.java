package br.ufu.katas.checkout;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
class CheckOutTest {
 int price(String items){ CheckOut c=CheckOut.withDefaultRules(); c.scan(items); return c.total(); }
 @ParameterizedTest @CsvSource({"'',0","A,50","B,30","C,20","D,15","AB,80","AA,100","AAA,130","AAAA,180","AAAAA,230","AAAAAA,260","BB,45","BBB,75","ABCD,115","DABABA,190"})
 void totals(String items,int expected){ assertEquals(expected,price(items)); }
 @Test void incremental(){ CheckOut c=CheckOut.withDefaultRules(); assertEquals(0,c.total()); c.scan('A'); assertEquals(50,c.total()); c.scan('A'); assertEquals(100,c.total()); c.scan('A'); assertEquals(130,c.total()); }
 @Test void orderDoesNotMatter(){ assertEquals(price("AAABBD"),price("BABADA")); }
 @Test void unknownItem(){ CheckOut c=CheckOut.withDefaultRules(); assertThrows(IllegalArgumentException.class,()->c.scan('E')); assertThrows(IllegalArgumentException.class,()->c.scan("AX")); }
 @Test void nullItems(){ CheckOut c=CheckOut.withDefaultRules(); assertThrows(IllegalArgumentException.class,()->c.scan(null)); }
}
