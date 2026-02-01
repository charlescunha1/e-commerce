package com.ecommerce_api.ecommerce.Service.Exception.ItemCarrinho;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class ItemCarrinhoNotFoundException extends NotFoundException {
    public ItemCarrinhoNotFoundException( ) {
        super("Item do carrinho não encontrado");
    }
}