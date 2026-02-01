package com.ecommerce_api.ecommerce.Dto.Categoria;

import com.ecommerce_api.ecommerce.Entity.Categoria;
import java.time.LocalDateTime;

public record CategoriaDto(
        Long id,
        String nome,
        String slug,
        String descricao,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idCategoriaPai
) {

    public static CategoriaDto fromEntity(Categoria categoria) {
        return new CategoriaDto(
                categoria.getId(),
                categoria.getNome(),
                categoria.getSlug(),
                categoria.getDescricao(),
                categoria.getDataInclusao(),
                categoria.getDataAtualizacao(),
                categoria.getIdUsuarioInclusao(),
                categoria.getIdUsuarioAtualizacao(),
                categoria.getCategoriaPai() != null ? categoria.getCategoriaPai().getId() : null
        );
    }
}