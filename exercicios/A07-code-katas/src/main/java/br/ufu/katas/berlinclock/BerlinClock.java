package br.ufu.katas.berlinclock;
import java.util.*;
/** Relógio de Berlim: 5 fileiras (segundos, 5h, 1h, 5min, 1min). */
public class BerlinClock {
 public List<String> convert(String time){
  if(time==null) throw new IllegalArgumentException("Horário nulo");
  String[] p=time.trim().split(":");
  if(p.length!=3) throw new IllegalArgumentException("Formato esperado HH:MM:SS: "+time);
  int h,m,s;
  try{ h=Integer.parseInt(p[0]); m=Integer.parseInt(p[1]); s=Integer.parseInt(p[2]); }
  catch(NumberFormatException e){ throw new IllegalArgumentException("Horário inválido: "+time); }
  if(h<0||h>24||m<0||m>59||s<0||s>59||(h==24&&(m!=0||s!=0)))
   throw new IllegalArgumentException("Horário fora do intervalo: "+time);
  return List.of(
   s%2==0?"Y":"O",
   row(h/5,4,'R'), row(h%5,4,'R'),
   minutesRow(m/5), row(m%5,4,'Y'));
 }
 private String row(int lit,int total,char color){
  StringBuilder sb=new StringBuilder();
  for(int i=0;i<total;i++) sb.append(i<lit?color:'O');
  return sb.toString();
 }
 private String minutesRow(int lit){
  StringBuilder sb=new StringBuilder();
  for(int i=0;i<11;i++) sb.append(i<lit?((i+1)%3==0?'R':'Y'):'O');
  return sb.toString();
 }
}
