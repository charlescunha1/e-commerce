package com.ecommerce_api.ecommerce.Dto.Categoria;

import com.ecommerce_api.ecommerce.Entity.Categoria;

public record CriarCategoriaDto(
        String nome,
        String slug,
        String descricao,
        Long idCategoriaPai) {

    public Categoria toEntity() {
        Categoria categoria = new Categoria();
        categoria.setNome(nome);
        categoria.setSlug(slug);
        categoria.setDescricao(descricao);
        return categoria;
    }
}