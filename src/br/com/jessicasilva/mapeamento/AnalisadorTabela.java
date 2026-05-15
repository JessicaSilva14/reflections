package br.com.jessicasilva.mapeamento;

import br.com.jessicasilva.anotacao.Tabela;

public class AnalisadorTabela {

    public static void imprimirNomeDaTabela(Object objeto) {
        // Obtém a classe do objeto em tempo de execução
        Class<?> classeObjeto = objeto.getClass();

        // Verifica se a anotação @Tabela está presente nesta classe
        if (classeObjeto.isAnnotationPresent(Tabela.class)) {
            // Captura a instância da anotação
            Tabela anotacao = classeObjeto.getAnnotation(Tabela.class);
            
            // Lê o valor configurado na propriedade 'value'
            String nomeTabela = anotacao.value();
            
            // Imprime o resultado limpo no console
            System.out.println(">>> Nome da tabela mapeada via Reflection: " + nomeTabela);
        } else {
            System.out.println("A classe " + classeObjeto.getSimpleName() + " não possui a anotação @Tabela.");
        }
    }
}