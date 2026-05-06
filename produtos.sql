-- ============================================================
-- Script : produtos.sql
-- Banco   : loja_db
-- Executa APÓS o script de categorias (necessita da tabela
-- categorias já existente para a FK funcionar).
-- ============================================================

CREATE TABLE IF NOT EXISTS produtos (
    id_produto   INT            AUTO_INCREMENT PRIMARY KEY,
    nome_produto VARCHAR(100)   NOT NULL,
    descricao    VARCHAR(255),
    preco        DECIMAL(10,2)  NOT NULL,
    estoque      INT            NOT NULL DEFAULT 0,
    id_categoria INT,
    data_criacao TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_produto_categoria
        FOREIGN KEY (id_categoria)
        REFERENCES categorias(id_categoria)
        ON DELETE SET NULL
);

-- ----------------------------------------------------------------
-- Dados fictícios — ajuste id_categoria conforme os IDs existentes
-- ----------------------------------------------------------------
INSERT INTO produtos (nome_produto, descricao, preco, estoque, id_categoria) VALUES
('Notebook Pro 15',    'Notebook com processador i7 e 16 GB RAM',           4999.99, 10, 1),
('Mouse Sem Fio',      'Mouse ergonômico com bateria recarregável',           129.90, 50, 1),
('Cadeira Gamer',      'Cadeira com suporte lombar e ajuste de altura',       899.00, 15, 2),
('Fone Bluetooth',     'Fone over-ear com cancelamento de ruído ativo',       349.90, 30, 1),
('Mesa de Escritório', 'Mesa com tampo em MDF 25 mm e estrutura de aço',      649.00,  8, 2);
