package com.ecommerce_api.ecommerce.Service.Exception.Entrega;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class EntregaNotFoundException extends NotFoundException {
    public EntregaNotFoundException() {
        super("Entrega não encontrada");
    }
}