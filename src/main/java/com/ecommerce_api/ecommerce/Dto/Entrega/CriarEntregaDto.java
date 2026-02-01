package com.ecommerce_api.ecommerce.Dto.Entrega;

import com.ecommerce_api.ecommerce.Entity.Entrega;

public record CriarEntregaDto(
        String transportadora,
        String codigoRastreio,
        Long idPedido) {

    public Entrega toEntity() {
        Entrega entrega = new Entrega();
        entrega.setTransportadora(transportadora);
        entrega.setCodigoRastreio(codigoRastreio);
        return entrega;
    }
}