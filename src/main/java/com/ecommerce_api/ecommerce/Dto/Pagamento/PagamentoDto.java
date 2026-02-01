package com.ecommerce_api.ecommerce.Dto.Pagamento;

import com.ecommerce_api.ecommerce.Entity.Pagamento;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoDto(
        Long id,
        String tipo,
        String status,
        String idTransacao,
        BigDecimal valor,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idPedido
) {

    public static PagamentoDto fromEntity(Pagamento pagamento) {
        return new PagamentoDto(
                pagamento.getId(),
                pagamento.getTipo(),
                pagamento.getStatus(),
                pagamento.getIdTransacao(),
                pagamento.getValor(),
                pagamento.getDataInclusao(),
                pagamento.getDataAtualizacao(),
                pagamento.getIdUsuarioInclusao(),
                pagamento.getIdUsuarioAtualizacao(),
                pagamento.getPedido() != null ? pagamento.getPedido().getId() : null
        );
    }
}