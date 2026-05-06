package br.com.web;

import br.com.dao.CategoriaDAO;
import br.com.model.Categoria;
import br.com.model.Produto;
import br.com.service.ProdutoService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProdutoService produtoService;
    private CategoriaDAO   categoriaDAO;

    @Override
    public void init() {
        produtoService = new ProdutoService();
        categoriaDAO   = new CategoriaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        if (acao == null || acao.equals("listar")) {
            listar(request, response);
            return;
        }

        switch (acao) {
            case "novo":
                request.setAttribute("listaCategorias", categoriaDAO.listar());
                request.getRequestDispatcher("/WEB-INF/views/produto-form.jsp")
                       .forward(request, response);
                break;
            case "editar":
                abrirEdicao(request, response);
                break;
            case "excluir":
                excluir(request, response);
                break;
            default:
                listar(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String idProdutoParam = request.getParameter("idProduto");
            String nome           = request.getParameter("nomeProduto");
            String descricao      = request.getParameter("descricao");
            double preco          = Double.parseDouble(
                                        request.getParameter("preco").replace(",", "."));
            int    estoque        = Integer.parseInt(request.getParameter("estoque"));
            String idCatParam     = request.getParameter("idCategoria");

            Produto produto = new Produto();
            produto.setNomeProduto(nome);
            produto.setDescricao(descricao);
            produto.setPreco(preco);
            produto.setEstoque(estoque);

            if (idCatParam != null && !idCatParam.isBlank()) {
                Categoria cat = new Categoria();
                cat.setIdCategoria(Integer.parseInt(idCatParam));
                produto.setCategoria(cat);
            }

            if (idProdutoParam != null && !idProdutoParam.isBlank()) {
                produto.setIdProduto(Integer.parseInt(idProdutoParam));
            }

            produtoService.salvarProduto(produto);
            response.sendRedirect(request.getContextPath() + "/produtos");

        } catch (IllegalArgumentException e) {
            request.setAttribute("erro", e.getMessage());
            request.setAttribute("listaCategorias", categoriaDAO.listar());
            request.getRequestDispatcher("/WEB-INF/views/produto-form.jsp")
                   .forward(request, response);
        }
    }

    // ----------------------------------------------------------------

    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("listaProdutos", produtoService.listarProdutos());
        request.getRequestDispatcher("/WEB-INF/views/produto-consulta.jsp")
               .forward(request, response);
    }

    private void abrirEdicao(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("produto", produtoService.buscarPorId(id));
        request.setAttribute("listaCategorias", categoriaDAO.listar());
        request.getRequestDispatcher("/WEB-INF/views/produto-form.jsp")
               .forward(request, response);
    }

    private void excluir(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        produtoService.excluirProduto(id);
        response.sendRedirect(request.getContextPath() + "/produtos");
    }
}
