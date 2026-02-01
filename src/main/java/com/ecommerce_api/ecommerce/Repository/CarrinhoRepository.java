package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.Carrinho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarrinhoRepository extends JpaRepository<Carrinho, Long> {
}