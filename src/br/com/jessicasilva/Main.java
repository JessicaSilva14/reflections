package br.com.jessicasilva;

import br.com.jessicasilva.mapeamento.AnalisadorTabela;
import br.com.jessicasilva.model.Produto; // Certifique-se de importar o seu modelo anotado

public class Main {
    public static void main(String[] args) {
        // Instancia um novo objeto do projeto anterior
        Produto produto = new Produto();
        
        System.out.println("Iniciando a leitura em tempo de execução...");
        
        // Executa a leitura isolada por Reflection
        AnalisadorTabela.imprimirNomeDaTabela(produto);
    }
}