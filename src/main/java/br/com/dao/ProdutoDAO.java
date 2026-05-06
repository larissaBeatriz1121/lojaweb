package br.com.dao;

import br.com.model.Categoria;
import br.com.model.Produto;
import br.com.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public List<Produto> listar() {
        List<Produto> produtos = new ArrayList<>();
        String sql =
            "SELECT p.id_produto, p.nome_produto, p.descricao, p.preco, p.estoque, " +
            "       p.id_categoria, c.nome_categoria " +
            "FROM   produtos p " +
            "LEFT JOIN categorias c ON p.id_categoria = c.id_categoria " +
            "ORDER BY p.id_produto";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                produtos.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos.", e);
        }

        return produtos;
    }

    public Produto buscarPorId(int id) {
        String sql =
            "SELECT p.id_produto, p.nome_produto, p.descricao, p.preco, p.estoque, " +
            "       p.id_categoria, c.nome_categoria " +
            "FROM   produtos p " +
            "LEFT JOIN categorias c ON p.id_categoria = c.id_categoria " +
            "WHERE  p.id_produto = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto por ID.", e);
        }

        return null;
    }

    public void inserir(Produto produto) {
        String sql =
            "INSERT INTO produtos (nome_produto, descricao, preco, estoque, id_categoria) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNomeProduto());
            stmt.setString(2, produto.getDescricao());
            stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getEstoque());
            definirCategoria(stmt, 5, produto.getCategoria());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto.", e);
        }
    }

    public void atualizar(Produto produto) {
        String sql =
            "UPDATE produtos " +
            "SET    nome_produto = ?, descricao = ?, preco = ?, estoque = ?, id_categoria = ? " +
            "WHERE  id_produto = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNomeProduto());
            stmt.setString(2, produto.getDescricao());
            stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getEstoque());
            definirCategoria(stmt, 5, produto.getCategoria());
            stmt.setInt(6, produto.getIdProduto());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto.", e);
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM produtos WHERE id_produto = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir produto.", e);
        }
    }

    // ----------------------------------------------------------------

    private Produto mapear(ResultSet rs) throws SQLException {
        Produto produto = new Produto();
        produto.setIdProduto(rs.getInt("id_produto"));
        produto.setNomeProduto(rs.getString("nome_produto"));
        produto.setDescricao(rs.getString("descricao"));
        produto.setPreco(rs.getDouble("preco"));
        produto.setEstoque(rs.getInt("estoque"));

        Categoria cat = new Categoria();
        cat.setIdCategoria(rs.getInt("id_categoria"));
        cat.setNomeCategoria(rs.getString("nome_categoria"));
        produto.setCategoria(cat);

        return produto;
    }

    private void definirCategoria(PreparedStatement stmt, int index, Categoria cat)
            throws SQLException {
        if (cat != null && cat.getIdCategoria() != null && cat.getIdCategoria() > 0) {
            stmt.setInt(index, cat.getIdCategoria());
        } else {
            stmt.setNull(index, Types.INTEGER);
        }
    }
}
