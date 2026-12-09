package br.ufu.tms.a09.katas;
import java.util.*;
public class PrimeFactors {
 public List<Integer> generate(int n){
  if(n<1)throw new IllegalArgumentException("Número inválido: "+n);
  List<Integer> fatores=new ArrayList<>();
  for(int d=2;d*d<=n;d++)while(n%d==0){fatores.add(d);n/=d;}
  if(n>1)fatores.add(n);
  return fatores;
 }
}
