package br.ufu.tms.a09.katas;
public class LeapYear {
 public boolean isLeapYear(int ano){
  if(ano<1)throw new IllegalArgumentException("Ano inválido: "+ano);
  return ano%400==0||(ano%4==0&&ano%100!=0);
 }
}
