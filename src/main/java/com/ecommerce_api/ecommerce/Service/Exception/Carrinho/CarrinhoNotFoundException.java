package com.ecommerce_api.ecommerce.Service.Exception.Carrinho;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class CarrinhoNotFoundException extends NotFoundException {
    public CarrinhoNotFoundException() {
        super("Carrinho não encontrado");
    }
}