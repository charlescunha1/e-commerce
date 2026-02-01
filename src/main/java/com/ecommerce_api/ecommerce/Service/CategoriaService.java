package com.ecommerce_api.ecommerce.Service;

import com.ecommerce_api.ecommerce.Dto.Categoria.*;
import com.ecommerce_api.ecommerce.Dto.PaginacaoResponse;
import com.ecommerce_api.ecommerce.Entity.Categoria;
import com.ecommerce_api.ecommerce.Repository.CategoriaRepository;
import com.ecommerce_api.ecommerce.Service.Exception.Categoria.CategoriaNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public CategoriaDto criarCategoria(CriarCategoriaDto dto) {
        Categoria categoria = dto.toEntity();
        categoria.setDataInclusao(LocalDateTime.now());

        return CategoriaDto.fromEntity(repository.save(categoria));
    }

    public CategoriaDto editarCategoria(Long id, CriarCategoriaDto dto) throws CategoriaNotFoundException {
        Categoria categoria = repository.findById(id).orElseThrow(CategoriaNotFoundException::new);
        categoria.setNome(dto.nome());
        categoria.setSlug(dto.slug());
        categoria.setDescricao(dto.descricao());
        categoria.setDataAtualizacao(LocalDateTime.now());
        //categoria.setCategoriaPai(dto.idCategoriaPai());

        return  CategoriaDto.fromEntity(repository.save(categoria));
    }

    public CategoriaDto obterCategoriaPorId(Long id) throws CategoriaNotFoundException {
        return CategoriaDto.fromEntity(repository.findById(id).orElseThrow(CategoriaNotFoundException::new));
    }

    public PaginacaoResponse listarCategorias(int page, int size, String nome, String slug) {
        var pageable = PageRequest.of(page, size);
        Page<Categoria> categoriasPaginadas = repository.findByFilters(nome, slug, pageable);
        List<CategoriaDto> categorias = categoriasPaginadas.map(CategoriaDto::fromEntity).toList();

        return new PaginacaoResponse<>(categorias, categoriasPaginadas.getTotalElements());
    }

    public void deletarCategoria(Long id) throws CategoriaNotFoundException {
        Categoria categoria = repository.findById(id).orElseThrow(CategoriaNotFoundException::new);
        repository.delete(categoria);
    }
}