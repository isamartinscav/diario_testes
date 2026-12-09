package br.ufu.tms.a09.unidades;
import java.util.*;
public class ConversorUnidades {
 private static final Map<String,Double> COMPRIMENTO=Map.of("m",1.0,"km",1000.0,"cm",0.01,"mi",1609.344,"in",0.0254);
 private static final Map<String,Double> PESO=Map.of("g",1.0,"kg",1000.0,"lb",453.59237,"oz",28.349523125);
 public double comprimento(double v,String de,String para){return converter(v,de,para,COMPRIMENTO);}
 public double peso(double v,String de,String para){return converter(v,de,para,PESO);}
 private double converter(double v,String de,String para,Map<String,Double> m){
  Double a=m.get(norm(de)),b=m.get(norm(para));
  if(a==null||b==null)throw new IllegalArgumentException("Unidade desconhecida: "+de+"->"+para);
  return v*a/b;
 }
 public double temperatura(double v,String de,String para){
  String a=normTemp(de),b=normTemp(para);
  double celsius=switch(a){case "C"->v;case "F"->(v-32)*5/9;case "K"->v-273.15;default->throw new IllegalArgumentException("Unidade desconhecida: "+de);};
  if(celsius<-273.15-1e-9)throw new IllegalArgumentException("Abaixo do zero absoluto");
  return switch(b){case "C"->celsius;case "F"->celsius*9/5+32;case "K"->celsius+273.15;default->throw new IllegalArgumentException("Unidade desconhecida: "+para);};
 }
 private String norm(String u){if(u==null)throw new IllegalArgumentException("Unidade nula");return u.trim().toLowerCase(Locale.ROOT);}
 private String normTemp(String u){if(u==null)throw new IllegalArgumentException("Unidade nula");return u.trim().toUpperCase(Locale.ROOT).replace("°","");}
}
