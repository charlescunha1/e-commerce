package com.ecommerce_api.ecommerce.Dto.ItemCarrinho;

import com.ecommerce_api.ecommerce.Entity.ItemCarrinho;

public record CriarItemCarrinhoDto(
        Long idProduto,
        Integer quantidade) {

    public ItemCarrinho toEntity() {
        ItemCarrinho item = new ItemCarrinho();
        item.setQuantidade(quantidade);
        return item;
    }
}