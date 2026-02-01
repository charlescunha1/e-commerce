package com.ecommerce_api.ecommerce.Controller;

import com.ecommerce_api.ecommerce.Dto.Categoria.CategoriaDto;
import com.ecommerce_api.ecommerce.Dto.Categoria.*;
import com.ecommerce_api.ecommerce.Dto.PaginacaoResponse;
import com.ecommerce_api.ecommerce.Service.CategoriaService;
import com.ecommerce_api.ecommerce.Service.Exception.Categoria.CategoriaNotFoundException;
import com.ecommerce_api.ecommerce.Service.Exception.Usuario.UsuarioNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/categoria")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaDto criarCategoria(HttpServletRequest request, @RequestBody CriarCategoriaDto dto)  {
        //Usuario usuario = getUsuarioSession(request);
        return service.criarCategoria(dto);
    }

    @PutMapping("{id}")
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.OK)
    public CategoriaDto editarCategoria(HttpServletRequest request, @PathVariable Long id,
                                    @RequestBody CriarCategoriaDto dto) throws UsuarioNotFoundException, CategoriaNotFoundException {
        //Usuario usuario = getUsuarioSession(request);
        return service.editarCategoria(id, dto);
    }

    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public CategoriaDto obterCategoriaPorId(HttpServletRequest request, @PathVariable Long id) throws UsuarioNotFoundException, CategoriaNotFoundException {
        return service.obterCategoriaPorId(id);
    }

    @GetMapping
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.OK)
    public PaginacaoResponse listarCategorias(
            HttpServletRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String slug) {
        return service.listarCategorias(page, size, nome, slug);
    }

    @DeleteMapping("{id}")
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.OK)
    public void deletarCategoria(HttpServletRequest request, @PathVariable Long id) throws UsuarioNotFoundException, CategoriaNotFoundException {
        service.deletarCategoria(id);
    }
}
