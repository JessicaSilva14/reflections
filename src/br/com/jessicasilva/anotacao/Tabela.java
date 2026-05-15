package br.com.jessicasilva.anotacao;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE) // Diz ao Java que isso se aplica a classes
@Retention(RetentionPolicy.RUNTIME) // Essencial! Diz que ela deve estar disponível em tempo de execução para o Reflection ler
public @interface Tabela {
    String value(); // Onde guardamos o nome da tabela
}