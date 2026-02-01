package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.Categoria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    @Query("""
    SELECT c FROM Categoria c
    WHERE (:nome IS NULL OR c.nome LIKE %:nome%)
      AND (:slug IS NULL OR c.slug LIKE %:slug%)
    """)
    Page<Categoria> findByFilters(@Param("nome") String nome,
                                  @Param("slug") String slug,
                                  Pageable pageable);

}