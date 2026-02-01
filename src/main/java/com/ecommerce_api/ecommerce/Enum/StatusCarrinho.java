package com.ecommerce_api.ecommerce.Enum;

import java.util.Arrays;

public enum StatusCarrinho {
    ATIVO("Carrinho em uso pelo usuário. Usuário adiciona/remove itens. Apenas 1 carrinho ATIVO por usuário"),
    ABANDONADO("Carrinho sem atividade por muito tempo. Ex: sem alterações por 24h"),
    CONVERTIDO("Carrinho que virou pedido. Não pode mais ser alterado"),
    CANCELADO("Carrinho cancelado manualmente. Usuário limpou o carrinho. Sessão expirada"),
    EXPIRADO("Carrinho inválido por regra do sistema. Produto ficou indisponível. Preço alterado drasticamente");

    private final String label;

    StatusCarrinho(String label) {
        this.label = label;
    }
    public String getLabel() {
        return label;
    }

//    public static StatusCarrinho fromLabel(String label) {
//        return Arrays.stream(values())
//                .filter(d -> d.label.equalsIgnoreCase(label))
//                .findFirst()
//                .orElse(null);
//    }
}