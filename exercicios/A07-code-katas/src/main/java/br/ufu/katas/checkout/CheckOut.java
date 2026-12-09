package br.ufu.katas.checkout;
import java.util.*;
/** Kata09 Back to the Checkout: A=50 (3 por 130), B=30 (2 por 45), C=20, D=15. */
public class CheckOut {
 public record PricingRule(int unitPrice,int specialQty,int specialPrice){}
 private final Map<Character,PricingRule> rules;
 private final Map<Character,Integer> counts=new HashMap<>();
 public CheckOut(Map<Character,PricingRule> rules){
  if(rules==null||rules.isEmpty()) throw new IllegalArgumentException("Regras de preço vazias");
  this.rules=Map.copyOf(rules);
 }
 public static CheckOut withDefaultRules(){
  return new CheckOut(Map.of(
   'A',new PricingRule(50,3,130),
   'B',new PricingRule(30,2,45),
   'C',new PricingRule(20,0,0),
   'D',new PricingRule(15,0,0)));
 }
 public void scan(char item){
  if(!rules.containsKey(item)) throw new IllegalArgumentException("Item desconhecido: "+item);
  counts.merge(item,1,Integer::sum);
 }
 public void scan(String items){
  if(items==null) throw new IllegalArgumentException("Itens nulos");
  for(char c: items.toCharArray()) scan(c);
 }
 public int total(){
  int total=0;
  for(var e: counts.entrySet()){
   PricingRule r=rules.get(e.getKey()); int qty=e.getValue();
   if(r.specialQty()>0) total += (qty/r.specialQty())*r.specialPrice() + (qty%r.specialQty())*r.unitPrice();
   else total += qty*r.unitPrice();
  }
  return total;
 }
}
