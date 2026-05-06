package br.com.service;

import br.com.dao.ProdutoDAO;
import br.com.model.Produto;

import java.util.List;

public class ProdutoService {

    private final ProdutoDAO produtoDAO = new ProdutoDAO();

    public void salvarProduto(Produto produto) {
        validarProduto(produto);
        if (produto.getIdProduto() == null) {
            produtoDAO.inserir(produto);
        } else {
            produtoDAO.atualizar(produto);
        }
    }

    public List<Produto> listarProdutos() {
        return produtoDAO.listar();
    }

    public Produto buscarPorId(int id) {
        return produtoDAO.buscarPorId(id);
    }

    public void excluirProduto(int id) {
        produtoDAO.excluir(id);
    }

    // ----------------------------------------------------------------

    private void validarProduto(Produto produto) {
        if (produto.getNomeProduto() == null || produto.getNomeProduto().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
        if (produto.getPreco() == null || produto.getPreco() <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        if (produto.getEstoque() == null || produto.getEstoque() < 0) {
            throw new IllegalArgumentException("O estoque não pode ser negativo.");
        }
    }
}
