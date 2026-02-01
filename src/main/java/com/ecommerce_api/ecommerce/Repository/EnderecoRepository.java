package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}