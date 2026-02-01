package com.ecommerce_api.ecommerce.Dto.Usuario;

import com.ecommerce_api.ecommerce.Entity.Usuario;

public record EditarUsuarioDto(
        String nome,
        String email,
        String senha,
        String role,
        String cpf,
        String telefone,
        Boolean ativo) {

    public Usuario toEntity() {
        return new Usuario(nome, email, senha, role, cpf, telefone, ativo);}
}
