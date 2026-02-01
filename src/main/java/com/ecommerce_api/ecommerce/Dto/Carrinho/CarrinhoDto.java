package com.ecommerce_api.ecommerce.Dto.Carrinho;

import com.ecommerce_api.ecommerce.Dto.ItemCarrinho.ItemCarrinhoDto;
import com.ecommerce_api.ecommerce.Entity.Carrinho;
import com.ecommerce_api.ecommerce.Enum.StatusCarrinho;
import java.time.LocalDateTime;
import java.util.List;

public record CarrinhoDto(
        Long id,
        StatusCarrinho status,
        LocalDateTime dataInclusao,
        LocalDateTime dataAtualizacao,
        Long idUsuarioInclusao,
        Long idUsuarioAtualizacao,
        Long idUsuario,
        List<ItemCarrinhoDto> itens) {

    public static CarrinhoDto fromEntity(Carrinho carrinho) {
        return new CarrinhoDto(
                carrinho.getId(),
                carrinho.getStatus(),
                carrinho.getDataInclusao(),
                carrinho.getDataAtualizacao(),
                carrinho.getIdUsuarioInclusao(),
                carrinho.getIdUsuarioAtualizacao(),
                carrinho.getUsuario() != null ? carrinho.getUsuario().getId() : null,
                carrinho.getItens() != null
                        ? carrinho.getItens().stream().map(ItemCarrinhoDto::fromEntity).toList() : List.of()
        );
    }
}