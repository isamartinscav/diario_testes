package br.ufu.tms.a09.katas;
import java.util.*;
import java.util.stream.*;
public class StringCalculator {
 public int add(String s){
  if(s==null||s.isEmpty())return 0;
  String delimitador=",|\n",corpo=s;
  if(s.startsWith("//")){
    int fim=s.indexOf("\n");
    if(fim<0)throw new IllegalArgumentException("Cabeçalho de delimitador inválido");
    String d=s.substring(2,fim);
    if(d.startsWith("[")&&d.endsWith("]")){
      delimitador=Arrays.stream(d.substring(1,d.length()-1).split("\\]\\["))
        .map(java.util.regex.Pattern::quote).collect(Collectors.joining("|"));
    }else delimitador=java.util.regex.Pattern.quote(d);
    corpo=s.substring(fim+1);
  }
  List<Integer> nums=Arrays.stream(corpo.split(delimitador)).filter(x->!x.isEmpty())
    .map(x->Integer.parseInt(x.trim())).toList();
  List<Integer> negativos=nums.stream().filter(n->n<0).toList();
  if(!negativos.isEmpty())throw new IllegalArgumentException("negatives not allowed: "+
    negativos.stream().map(String::valueOf).collect(Collectors.joining(", ")));
  return nums.stream().filter(n->n<=1000).mapToInt(Integer::intValue).sum();
 }
}
