package br.ufu.katas.fizzbuzz;
import java.util.*;
import java.util.stream.*;
public class FizzBuzz {
 public String fizzBuzz(int n){
  if(n<=0) throw new IllegalArgumentException("Número deve ser positivo: "+n);
  if(n%15==0) return "FizzBuzz";
  if(n%3==0) return "Fizz";
  if(n%5==0) return "Buzz";
  return String.valueOf(n);
 }
 public List<String> sequence(int from,int to){
  if(from<=0||to<from) throw new IllegalArgumentException("Intervalo inválido: "+from+"-"+to);
  return IntStream.rangeClosed(from,to).mapToObj(this::fizzBuzz).toList();
 }
}
