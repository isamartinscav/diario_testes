package br.ufu.tms.a09.senhas;
import java.util.*;
public class ValidadorSenhas {
 public boolean valida(String s){return erros(s).isEmpty();}
 public List<String> erros(String s){
  List<String> e=new ArrayList<>();
  if(s==null){e.add("senha nula");return e;}
  if(s.length()<8)e.add("pelo menos 8 caracteres");
  if(s.chars().noneMatch(Character::isUpperCase))e.add("pelo menos uma letra maiúscula");
  if(s.chars().noneMatch(Character::isLowerCase))e.add("pelo menos uma letra minúscula");
  if(s.chars().noneMatch(Character::isDigit))e.add("pelo menos um número");
  if(s.chars().noneMatch(c->!Character.isLetterOrDigit(c)&&!Character.isWhitespace(c)))e.add("pelo menos um caractere especial");
  if(s.chars().anyMatch(Character::isWhitespace))e.add("sem espaços em branco");
  return e;
 }
}
