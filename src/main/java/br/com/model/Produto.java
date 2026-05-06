package br.com.model;

public class Produto {

    private Integer  idProduto;
    private String   nomeProduto;
    private String   descricao;
    private Double   preco;
    private Integer  estoque;
    private Categoria categoria;

    public Produto() {}

    public Produto(Integer idProduto, String nomeProduto, String descricao,
                   Double preco, Integer estoque, Categoria categoria) {
        this.idProduto  = idProduto;
        this.nomeProduto = nomeProduto;
        this.descricao  = descricao;
        this.preco      = preco;
        this.estoque    = estoque;
        this.categoria  = categoria;
    }

    public Integer getIdProduto()                    { return idProduto; }
    public void    setIdProduto(Integer idProduto)   { this.idProduto = idProduto; }

    public String  getNomeProduto()                        { return nomeProduto; }
    public void    setNomeProduto(String nomeProduto)      { this.nomeProduto = nomeProduto; }

    public String  getDescricao()                    { return descricao; }
    public void    setDescricao(String descricao)    { this.descricao = descricao; }

    public Double  getPreco()                        { return preco; }
    public void    setPreco(Double preco)            { this.preco = preco; }

    public Integer getEstoque()                      { return estoque; }
    public void    setEstoque(Integer estoque)       { this.estoque = estoque; }

    public Categoria getCategoria()                       { return categoria; }
    public void      setCategoria(Categoria categoria)    { this.categoria = categoria; }

    @Override
    public String toString() {
        return "Produto{id=" + idProduto + ", nome='" + nomeProduto
                + "', preco=" + preco + ", estoque=" + estoque + "}";
    }
}
