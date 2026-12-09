package br.ufu.tms.a09.moedas;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ConversorMoedasTest{
 @Mock ProvedorTaxaCambio provedor;
 ConversorMoedas conversor;
 @BeforeEach void setUp(){conversor=new ConversorMoedas(provedor);}
 @Test void exemploDoSlide(){when(provedor.taxa(Moeda.USD,Moeda.BRL)).thenReturn(5.0);
   assertEquals(50.0,conversor.converter(10,Moeda.USD,Moeda.BRL),1e-9);}
 @Test void porCodigo(){when(provedor.taxa(Moeda.EUR,Moeda.BRL)).thenReturn(6.0);
   assertEquals(60.0,conversor.converter(10,"eur","BRL"),1e-9);}
 @Test void porNomeAmigavel(){when(provedor.taxa(Moeda.USD,Moeda.BRL)).thenReturn(5.0);
   assertEquals(50.0,conversor.converterPorNome(10,"Dólar Americano","Real Brasileiro"),1e-9);}
 @Test void mesmaMoedaNaoConsultaProvedor(){assertEquals(10,conversor.converter(10,Moeda.BRL,Moeda.BRL));
   verifyNoInteractions(provedor);}
 @Test void nomesAmigaveis(){assertEquals("Dólar Australiano",Moeda.AUD.nomeAmigavel());
   assertEquals("Peso Argentino",Moeda.ARS.nomeAmigavel());
   assertEquals("Peso Chileno",Moeda.CLP.nomeAmigavel());
   assertEquals("EUR - Euro da União Europeia",Moeda.EUR.descricao());}
 @Test void invalidos(){assertThrows(IllegalArgumentException.class,()->conversor.converter(-1,Moeda.USD,Moeda.BRL));
   assertThrows(IllegalArgumentException.class,()->conversor.converter(1,"XXX","BRL"));
   assertThrows(IllegalArgumentException.class,()->conversor.converterPorNome(1,"Moeda X","Real Brasileiro"));}
 @Test void taxaInvalida(){when(provedor.taxa(Moeda.USD,Moeda.BRL)).thenReturn(0.0);
   assertThrows(IllegalStateException.class,()->conversor.converter(10,Moeda.USD,Moeda.BRL));}
}
