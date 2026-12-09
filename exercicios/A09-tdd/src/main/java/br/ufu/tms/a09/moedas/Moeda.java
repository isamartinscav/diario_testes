package br.ufu.tms.a09.moedas;
import java.util.*;
public enum Moeda {
 USD("Dólar Americano"), EUR("Euro da União Europeia"), BRL("Real Brasileiro"),
 GBP("Libra Esterlina"), JPY("Iene Japonês"), AUD("Dólar Australiano"),
 CAD("Dólar Canadense"), CHF("Franco Suíço"), CNY("Yuan Chinês"),
 ARS("Peso Argentino"), CLP("Peso Chileno"), MXN("Peso Mexicano");
 private final String nomeAmigavel;
 Moeda(String n){nomeAmigavel=n;}
 public String codigo(){return name();}
 public String nomeAmigavel(){return nomeAmigavel;}
 public String descricao(){return codigo()+" - "+nomeAmigavel;}
 public static Moeda porCodigo(String c){
   if(c==null) throw new IllegalArgumentException("Código de moeda nulo");
   try{return valueOf(c.trim().toUpperCase(Locale.ROOT));}
   catch(IllegalArgumentException e){throw new IllegalArgumentException("Moeda desconhecida: "+c);}
 }
 public static Moeda porNomeAmigavel(String nome){
   if(nome==null) throw new IllegalArgumentException("Nome de moeda nulo");
   String n=nome.trim();
   for(Moeda m:values()) if(m.nomeAmigavel.equalsIgnoreCase(n)||m.codigo().equalsIgnoreCase(n)) return m;
   throw new IllegalArgumentException("Moeda desconhecida: "+nome);
 }
}
