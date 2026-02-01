package com.ecommerce_api.ecommerce.Service.Exception.Pagamento;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class PagamentoNotFoundException extends NotFoundException {
    public PagamentoNotFoundException( ) {
        super("Pagamento não encontrado.");
    }
}