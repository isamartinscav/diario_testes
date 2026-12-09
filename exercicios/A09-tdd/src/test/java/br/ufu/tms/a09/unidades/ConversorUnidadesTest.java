package br.ufu.tms.a09.unidades;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ConversorUnidadesTest{
 ConversorUnidades c=new ConversorUnidades(); static final double E=1e-9;
 @Test void comprimento(){assertEquals(1000,c.comprimento(1,"km","m"),E);
  assertEquals(100,c.comprimento(1,"m","cm"),E);
  assertEquals(1609.344,c.comprimento(1,"mi","m"),1e-6);
  assertEquals(2.54,c.comprimento(1,"in","cm"),E);
  assertEquals(1,c.comprimento(100,"cm","m"),E);}
 @Test void peso(){assertEquals(1000,c.peso(1,"kg","g"),E);
  assertEquals(453.59237,c.peso(1,"lb","g"),1e-6);
  assertEquals(16,c.peso(1,"lb","oz"),1e-9);
  assertEquals(1,c.peso(1000,"g","kg"),E);}
 @Test void temperatura(){assertEquals(212,c.temperatura(100,"C","F"),E);
  assertEquals(0,c.temperatura(32,"F","C"),E);
  assertEquals(273.15,c.temperatura(0,"C","K"),E);
  assertEquals(-273.15,c.temperatura(0,"K","C"),E);
  assertEquals(37,c.temperatura(98.6,"F","C"),1e-9);}
 @Test void invalidas(){assertThrows(IllegalArgumentException.class,()->c.comprimento(1,"m","kg"));
  assertThrows(IllegalArgumentException.class,()->c.peso(1,"kg","m"));
  assertThrows(IllegalArgumentException.class,()->c.temperatura(-300,"C","K"));
  assertThrows(IllegalArgumentException.class,()->c.temperatura(0,"X","C"));}
}
