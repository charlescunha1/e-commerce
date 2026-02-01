package com.ecommerce_api.ecommerce.Dto.Carrinho;

import com.ecommerce_api.ecommerce.Entity.Carrinho;
import com.ecommerce_api.ecommerce.Enum.StatusCarrinho;

public record CriarCarrinhoDto(
        StatusCarrinho status,
        Long idUsuario) {

    public Carrinho toEntity() {
        Carrinho carrinho = new Carrinho();
        carrinho.setStatus(status);
        return carrinho;
    }
}
