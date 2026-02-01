package com.ecommerce_api.ecommerce.Service.Exception.Usuario;

import com.ecommerce_api.ecommerce.Service.Exception.NotFoundException;

public class UsuarioNotFoundException extends NotFoundException {
    public UsuarioNotFoundException() {
        super("Usuário não encontrado!");
    }
}