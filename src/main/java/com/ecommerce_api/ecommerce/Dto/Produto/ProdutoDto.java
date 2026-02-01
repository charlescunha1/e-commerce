package com.ecommerce_api.ecommerce.Dto.Produto;

import com.ecommerce_api.ecommerce.Entity.Produto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoDto(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        BigDecimal precoPromocional,
        String sku,
        Integer estoque,
        Double peso,
        Boolean ativo,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idCategoria) {

    public static ProdutoDto fromEntity(Produto produto) {
        return new ProdutoDto(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getPrecoPromocional(),
                produto.getSku(),
                produto.getEstoque(),
                produto.getPeso(),
                produto.getAtivo(),
                produto.getDataInclusao(),
                produto.getDataAtualizacao(),
                produto.getIdUsuarioInclusao(),
                produto.getIdUsuarioAtualizacao(),
                produto.getCategoria() != null ? produto.getCategoria().getId() : null
        );
    }
}