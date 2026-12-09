package br.ufu.tms.a09.moedas;
import java.util.Objects;
public class ConversorMoedas {
 private final ProvedorTaxaCambio provedor;
 public ConversorMoedas(ProvedorTaxaCambio p){provedor=Objects.requireNonNull(p);}
 public double converter(double valor, Moeda origem, Moeda destino){
   if(origem==null||destino==null) throw new IllegalArgumentException("Moeda nula");
   if(valor<0||Double.isNaN(valor)) throw new IllegalArgumentException("Valor inválido: "+valor);
   if(origem==destino) return valor;
   double taxa=provedor.taxa(origem,destino);
   if(taxa<=0||Double.isNaN(taxa)) throw new IllegalStateException("Taxa inválida: "+taxa);
   return valor*taxa;
 }
 public double converter(double valor,String origem,String destino){
   return converter(valor,Moeda.porCodigo(origem),Moeda.porCodigo(destino));
 }
 public double converterPorNome(double valor,String origem,String destino){
   return converter(valor,Moeda.porNomeAmigavel(origem),Moeda.porNomeAmigavel(destino));
 }
}
