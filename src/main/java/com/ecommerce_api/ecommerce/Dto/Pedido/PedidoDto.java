package com.ecommerce_api.ecommerce.Dto.Pedido;

import com.ecommerce_api.ecommerce.Dto.ItemPedido.ItemPedidoDto;
import com.ecommerce_api.ecommerce.Entity.Pedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoDto(
        Long id,
        String status,
        BigDecimal valorTotal,
        BigDecimal frete,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idUsuario,
        Long idEndereco,
        List<ItemPedidoDto> itens
) {

    public static PedidoDto fromEntity(Pedido pedido) {
        return new PedidoDto(
                pedido.getId(),
                pedido.getStatus(),
                pedido.getValorTotal(),
                pedido.getFrete(),
                pedido.getDataInclusao(),
                pedido.getDataAtualizacao(),
                pedido.getIdUsuarioInclusao(),
                pedido.getIdUsuarioAtualizacao(),
                pedido.getUsuario() != null ? pedido.getUsuario().getId() : null,
                pedido.getEndereco() != null ? pedido.getEndereco().getId() : null,
                pedido.getItens() != null
                        ? pedido.getItens().stream().map(ItemPedidoDto::fromEntity).toList() : List.of()
        );
    }
}