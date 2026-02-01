package com.ecommerce_api.ecommerce.Dto.Produto;

import com.ecommerce_api.ecommerce.Entity.Produto;
import java.math.BigDecimal;

public record CriarProdutoDto(
        String nome,
        String descricao,
        BigDecimal preco,
        BigDecimal precoPromocional,
        String sku,
        Integer estoque,
        Double peso,
        Boolean ativo,
        Long idCategoria
) {

    public Produto toEntity() {
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setDescricao(descricao);
        produto.setPreco(preco);
        produto.setPrecoPromocional(precoPromocional);
        produto.setSku(sku);
        produto.setEstoque(estoque);
        produto.setPeso(peso);
        produto.setAtivo(ativo);
        return produto;
    }
}