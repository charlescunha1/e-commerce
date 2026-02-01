package com.ecommerce_api.ecommerce.Dto.Entrega;

import com.ecommerce_api.ecommerce.Entity.Entrega;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record EntregaDto(
        Long id,
        String codigoRastreio,
        String transportadora,
        String status,
        LocalDate dataEnvio,
        LocalDate dataEntrega,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idPedido
) {

    public static EntregaDto fromEntity(Entrega entrega) {
        return new EntregaDto(
                entrega.getId(),
                entrega.getCodigoRastreio(),
                entrega.getTransportadora(),
                entrega.getStatus(),
                entrega.getDataEnvio(),
                entrega.getDataEntrega(),
                entrega.getDataInclusao(),
                entrega.getDataAtualizacao(),
                entrega.getIdUsuarioInclusao(),
                entrega.getIdUsuarioAtualizacao(),
                entrega.getPedido() != null ? entrega.getPedido().getId() : null
        );
    }
}