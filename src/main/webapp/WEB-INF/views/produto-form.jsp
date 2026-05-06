<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>
        <c:choose>
            <c:when test="${not empty produto.idProduto}">Alterar Produto</c:when>
            <c:otherwise>Incluir Produto</c:otherwise>
        </c:choose>
    </title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page page-center">
    <div class="form-card">

        <h1>
            <c:choose>
                <c:when test="${not empty produto.idProduto}">Alterar Produto</c:when>
                <c:otherwise>Incluir Produto</c:otherwise>
            </c:choose>
        </h1>
        <p class="subtitle">Preencha os campos abaixo e salve para retornar à consulta de produtos.</p>

        <c:if test="${not empty erro}">
            <div style="background:#fee2e2;color:#991b1b;border-radius:10px;padding:12px 16px;margin-bottom:16px;">
                ${erro}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/produtos" method="post" class="form-grid">
            <input type="hidden" name="idProduto" value="${produto.idProduto}">

            <div class="form-group">
                <label for="nomeProduto">Nome do produto</label>
                <input id="nomeProduto" type="text" name="nomeProduto"
                       value="${produto.nomeProduto}" required maxlength="100">
            </div>

            <div class="form-group">
                <label for="descricao">Descrição</label>
                <textarea id="descricao" name="descricao" rows="3">${produto.descricao}</textarea>
            </div>

            <div class="cols-2">
                <div class="form-group">
                    <label for="preco">Preço (R$)</label>
                    <input id="preco" type="number" step="0.01" min="0.01"
                           name="preco" value="${produto.preco}" required>
                </div>
                <div class="form-group">
                    <label for="estoque">Estoque</label>
                    <input id="estoque" type="number" min="0"
                           name="estoque" value="${produto.estoque}" required>
                </div>
            </div>

            <div class="form-group">
                <label for="idCategoria">Categoria</label>
                <select id="idCategoria" name="idCategoria">
                    <option value="">-- Sem categoria --</option>
                    <c:forEach var="cat" items="${listaCategorias}">
                        <option value="${cat.idCategoria}"
                            <c:if test="${cat.idCategoria == produto.categoria.idCategoria}">selected</c:if>>
                            ${cat.nomeCategoria}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button class="btn btn-primary" type="submit">Salvar</button>
                <a class="btn btn-secondary" href="${pageContext.request.contextPath}/produtos">Cancelar</a>
            </div>
        </form>

    </div>
</div>
</body>
</html>
