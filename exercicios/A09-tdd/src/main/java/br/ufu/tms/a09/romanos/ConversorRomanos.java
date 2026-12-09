package br.ufu.tms.a09.romanos;
public class ConversorRomanos {
 private static final int[] V={1000,900,500,400,100,90,50,40,10,9,5,4,1};
 private static final String[] S={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
 public String paraRomano(int n){
  if(n<1||n>3999)throw new IllegalArgumentException("Fora de 1..3999: "+n);
  StringBuilder sb=new StringBuilder();
  for(int i=0;i<V.length;i++)while(n>=V[i]){sb.append(S[i]);n-=V[i];}
  return sb.toString();
 }
 public int paraArabico(String r){
  if(r==null||r.isBlank())throw new IllegalArgumentException("Romano vazio");
  String s=r.trim().toUpperCase();
  int total=0,idx=0;
  // consome na ordem canônica; qualquer resto/ordem errada é inválido
  for(int i=0;i<V.length;i++){
    while(s.startsWith(S[i],idx)){total+=V[i];idx+=S[i].length();}
  }
  if(idx!=s.length()||total<1||total>3999||!paraRomano(total).equals(s))
    throw new IllegalArgumentException("Romano inválido: "+r);
  return total;
 }
}
