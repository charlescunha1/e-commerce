package com.ecommerce_api.ecommerce.Service.Exception.Produto;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class ProdutoNotFoundException extends NotFoundException {
    public ProdutoNotFoundException( ) {
        super("Produto não encontrado.");
    }
}