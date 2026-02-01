package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
}