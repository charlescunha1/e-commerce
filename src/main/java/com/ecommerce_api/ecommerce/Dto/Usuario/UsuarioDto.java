package com.ecommerce_api.ecommerce.Dto.Usuario;

import com.ecommerce_api.ecommerce.Entity.Usuario;
import java.time.LocalDateTime;

public record UsuarioDto(
        Long id,
        String nome,
        String email,
        String senha,
        String role,
        String cpf,
        String telefone,
        Boolean ativo,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao) {

    public static UsuarioDto fromEntity(Usuario usuario) {
        return new UsuarioDto(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getSenha(),
                usuario.getRole(),
                usuario.getCpf(),
                usuario.getTelefone(),
                usuario.getAtivo(),
                usuario.getDataInclusao(),
                usuario.getDataAtualizacao(),
                usuario.getIdUsuarioInclusao(),
                usuario.getIdUsuarioAtualizacao()
        );
    }
}
