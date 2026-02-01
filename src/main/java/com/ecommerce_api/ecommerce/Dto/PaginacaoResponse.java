package com.ecommerce_api.ecommerce.Dto;

import java.util.List;

public record PaginacaoResponse<T>(
        List<T> content,
        long total) { }