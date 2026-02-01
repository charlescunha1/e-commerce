package com.ecommerce_api.ecommerce.Service.Exception.Pedido;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class PedidoNotFoundException extends NotFoundException {
    public PedidoNotFoundException( ) {
        super("Pedido não encontrado.");
    }
}