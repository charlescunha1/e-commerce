package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
