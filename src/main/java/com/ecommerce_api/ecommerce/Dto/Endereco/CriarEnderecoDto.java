package com.ecommerce_api.ecommerce.Dto.Endereco;

import com.ecommerce_api.ecommerce.Entity.Endereco;

public record CriarEnderecoDto(
        String cep,
        String rua,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String estado,
        String pais,
        Boolean enderecoPrincipal,
        Long idUsuario) {

    public Endereco toEntity() {
        Endereco endereco = new Endereco();
        endereco.setCep(cep);
        endereco.setRua(rua);
        endereco.setNumero(numero);
        endereco.setComplemento(complemento);
        endereco.setBairro(bairro);
        endereco.setCidade(cidade);
        endereco.setEstado(estado);
        endereco.setPais(pais);
        endereco.setEnderecoPrincipal(enderecoPrincipal);
        return endereco;
    }
}