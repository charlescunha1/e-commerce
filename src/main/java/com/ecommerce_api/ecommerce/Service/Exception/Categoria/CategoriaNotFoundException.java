package com.ecommerce_api.ecommerce.Service.Exception.Categoria;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class CategoriaNotFoundException extends NotFoundException {
    public CategoriaNotFoundException( ) {
        super("Categoria não encontrada");
    }
}