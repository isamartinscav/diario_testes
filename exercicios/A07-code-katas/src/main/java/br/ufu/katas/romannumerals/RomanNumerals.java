package br.ufu.katas.romannumerals;
import java.util.*;
public class RomanNumerals {
 private static final int[] V={1000,900,500,400,100,90,50,40,10,9,5,4,1};
 private static final String[] S={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
 public String toRoman(int n){
  if(n<1||n>3999) throw new IllegalArgumentException("Número fora do intervalo 1-3999: "+n);
  StringBuilder sb=new StringBuilder();
  for(int i=0;i<V.length;i++) while(n>=V[i]){sb.append(S[i]);n-=V[i];}
  return sb.toString();
 }
 public int fromRoman(String roman){
  if(roman==null||roman.isBlank()) throw new IllegalArgumentException("Numeral romano vazio");
  String r=roman.trim().toUpperCase(Locale.ROOT);
  Map<Character,Integer> m=Map.of('I',1,'V',5,'X',10,'L',50,'C',100,'D',500,'M',1000);
  int total=0;
  for(int i=0;i<r.length();i++){
   Integer cur=m.get(r.charAt(i));
   if(cur==null) throw new IllegalArgumentException("Caractere inválido: "+r.charAt(i));
   int next=(i+1<r.length())?m.getOrDefault(r.charAt(i+1),0):0;
   total += (cur<next)?-cur:cur;
  }
  // valida forma canônica (rejeita IIII, VX, IC etc.)
  if(total<1||total>3999||!toRoman(total).equals(r)) throw new IllegalArgumentException("Numeral romano inválido: "+roman);
  return total;
 }
}
