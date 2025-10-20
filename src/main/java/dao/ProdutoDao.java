package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDao {
    private ConexaoBD fabricaDeConexoes;

    public ProdutoDao(ConexaoBD conexao) {
        this.fabricaDeConexoes = conexao;
    }

    public List<Produto> buscarProdutos() throws Exception {
        List<Produto> listaDeProdutos = new ArrayList<>();
        String sql = "SELECT id, nome, descricao, quantidade_estoque, preco FROM produtos LIMIT 5";

        Connection conexao = null;
        PreparedStatement statement = null;
        ResultSet resultado = null;

        try {
            conexao = fabricaDeConexoes.obterConexao();
            statement = conexao.prepareStatement(sql);
            resultado = statement.executeQuery();

            while (resultado.next()) {
                Produto item = new Produto();
                item.setId(resultado.getInt("id"));
                item.setNome(resultado.getString("nome"));
                item.setDescricao(resultado.getString("descricao"));
                item.setQuantidade(resultado.getInt("quantidade_estoque"));
                item.setPreco(resultado.getDouble("preco"));
                listaDeProdutos.add(item);
            }
        } catch (Exception e) {
            System.err.println("Falha ao buscar produtos do banco.");
            throw e;
        } finally {
            if (resultado != null) resultado.close();
            if (statement != null) statement.close();
            if (conexao != null) fabricaDeConexoes.fecharConexao(conexao);
        }

        return listaDeProdutos;
    }
}