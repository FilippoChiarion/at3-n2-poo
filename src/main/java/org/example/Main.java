package org.example;

import dao.ConexaoMySQL;
import dao.Produto;
import dao.ProdutoDao;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Iniciando sistema para listar produtos do banco de dados...");

        ConexaoMySQL conector = new ConexaoMySQL();
        ProdutoDao gerenciadorDeProdutos = new ProdutoDao(conector);

        try {
            List<Produto> produtos = gerenciadorDeProdutos.buscarProdutos();

            if (produtos.isEmpty()) {
                System.out.println("A consulta foi bem-sucedida, mas nenhum produto foi encontrado.");
            } else {
                System.out.println("\n=== LISTA DE PRODUTOS CADASTRADOS ===");
                for (Produto produtoAtual : produtos) {
                    System.out.println(produtoAtual);
                }
            }

        } catch (Exception e) {
            System.err.println("\nERRO: Ocorreu um problema durante a execução.");
            System.err.println("Detalhes do erro: " + e.getMessage());
        }

        System.out.println("\nFim do programa.");
    }
}