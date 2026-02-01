package com.ecommerce_api.ecommerce.Dto.Pedido;

import com.ecommerce_api.ecommerce.Entity.Pedido;
import java.math.BigDecimal;

public record CriarPedidoDto(
        Long idUsuario,
        Long idEndereco,
        BigDecimal frete) {

    public Pedido toEntity() {
        Pedido pedido = new Pedido();
        pedido.setFrete(frete);
        return pedido;
    }
}