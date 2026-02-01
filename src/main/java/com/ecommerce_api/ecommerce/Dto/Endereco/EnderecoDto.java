package com.ecommerce_api.ecommerce.Dto.Endereco;

import com.ecommerce_api.ecommerce.Entity.Endereco;
import java.time.LocalDateTime;

public record EnderecoDto(
        Long id,
        String cep,
        String rua,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String estado,
        String pais,
        Boolean enderecoPrincipal,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idUsuario
) {

    public static EnderecoDto fromEntity(Endereco endereco) {
        return new EnderecoDto(
                endereco.getId(),
                endereco.getCep(),
                endereco.getRua(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado(),
                endereco.getPais(),
                endereco.getEnderecoPrincipal(),
                endereco.getDataInclusao(),
                endereco.getDataAtualizacao(),
                endereco.getIdUsuarioInclusao(),
                endereco.getIdUsuarioAtualizacao(),
                endereco.getUsuario() != null ? endereco.getUsuario().getId() : null
        );
    }
}