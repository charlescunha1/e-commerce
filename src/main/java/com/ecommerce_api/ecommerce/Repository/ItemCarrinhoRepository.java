package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.ItemCarrinho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemCarrinhoRepository extends JpaRepository<ItemCarrinho, Long> {
}