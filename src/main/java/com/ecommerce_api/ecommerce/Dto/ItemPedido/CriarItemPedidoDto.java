package com.ecommerce_api.ecommerce.Dto.ItemPedido;

import com.ecommerce_api.ecommerce.Entity.ItemPedido;

public record CriarItemPedidoDto(
        Long idProduto,
        Integer quantidade) {

    public ItemPedido toEntity() {
        ItemPedido item = new ItemPedido();
        item.setQuantidade(quantidade);
        return item;
    }
}