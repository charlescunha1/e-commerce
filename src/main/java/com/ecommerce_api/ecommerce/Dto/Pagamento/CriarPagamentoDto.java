package com.ecommerce_api.ecommerce.Dto.Pagamento;

import com.ecommerce_api.ecommerce.Entity.Pagamento;
import java.math.BigDecimal;

public record CriarPagamentoDto(
        String tipo,
        BigDecimal valor,
        Long idPedido) {

    public Pagamento toEntity() {
        Pagamento pagamento = new Pagamento();
        pagamento.setTipo(tipo);
        pagamento.setValor(valor);
        return pagamento;
    }
}