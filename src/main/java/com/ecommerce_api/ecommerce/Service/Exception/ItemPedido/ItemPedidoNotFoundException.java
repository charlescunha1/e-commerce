package com.ecommerce_api.ecommerce.Service.Exception.ItemPedido;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class ItemPedidoNotFoundException extends NotFoundException {
    public ItemPedidoNotFoundException( ) {
        super("Item do pedido não encontrado");
    }
}