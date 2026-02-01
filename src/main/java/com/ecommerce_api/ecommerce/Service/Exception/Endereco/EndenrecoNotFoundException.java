package com.ecommerce_api.ecommerce.Service.Exception.Endereco;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class EndenrecoNotFoundException extends NotFoundException {
    public EndenrecoNotFoundException() {
        super("Endereço não encontrado");
    }
}