package com.ecommerce_api.ecommerce.Repository;

import com.ecommerce_api.ecommerce.Entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query("SELECT u FROM Usuario u WHERE " +
            "(:nome IS NULL OR u.nome LIKE %:nome%) AND " +
            "(:email IS NULL OR u.email LIKE %:email%) AND " +
            "(COALESCE(:ativo, u.ativo) = u.ativo)")
    Page<Usuario> findByFilters(@Param("nome") String nome,
                                @Param("email") String email,
                                @Param("ativo") Boolean ativo,
                                Pageable pageable);
}