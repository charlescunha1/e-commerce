package com.ecommerce_api.ecommerce.Dto.ItemCarrinho;

import com.ecommerce_api.ecommerce.Entity.ItemCarrinho;
import java.math.BigDecimal;

public record ItemCarrinhoDto(
        Long id,
        Long idProduto,
        Integer quantidade,
        BigDecimal precoUnitario) {

    public static ItemCarrinhoDto fromEntity(ItemCarrinho item) {
        return new ItemCarrinhoDto(
                item.getId(),
                item.getProduto() != null ? item.getProduto().getId() : null,
                item.getQuantidade(),
                item.getPrecoUnitario()
        );
    }
}