package br.ufu.tms.a09.senhas;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;
class ValidadorSenhasTest{
 ValidadorSenhas v=new ValidadorSenhas();
 @Test void valida(){assertTrue(v.valida("Senha@123"));assertTrue(v.erros("Abcdef1#").isEmpty());}
 @ParameterizedTest @ValueSource(strings={"Ab1@","senhaforte1@","SENHAFORTE1@","SenhaForte@","SenhaForte1","Senha @123",""})
 void invalidas(String s){assertFalse(v.valida(s),s);}
 @Test void nulaEErros(){assertFalse(v.valida(null));assertFalse(v.erros("abc").isEmpty());}
}
