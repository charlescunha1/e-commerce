package com.ecommerce_api.ecommerce.Dto.ItemPedido;

import com.ecommerce_api.ecommerce.Entity.ItemPedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ItemPedidoDto(
        Long id,
        Integer quantidade,
        BigDecimal precoUnitario,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idPedido,
        Long idProduto
) {

    public static ItemPedidoDto fromEntity(ItemPedido itemPedido) {
        return new ItemPedidoDto(
                itemPedido.getId(),
                itemPedido.getQuantidade(),
                itemPedido.getPrecoUnitario(),
                itemPedido.getDataInclusao(),
                itemPedido.getDataAtualizacao(),
                itemPedido.getIdUsuarioInclusao(),
                itemPedido.getIdUsuarioAtualizacao(),
                itemPedido.getPedido() != null ? itemPedido.getPedido().getId() : null,
                itemPedido.getProduto() != null ? itemPedido.getProduto().getId() : null
        );
    }
}