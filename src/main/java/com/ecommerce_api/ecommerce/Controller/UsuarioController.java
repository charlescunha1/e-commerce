package com.ecommerce_api.ecommerce.Controller;

import com.ecommerce_api.ecommerce.Dto.PaginacaoResponse;
import com.ecommerce_api.ecommerce.Dto.Usuario.*;
import com.ecommerce_api.ecommerce.Service.Exception.Usuario.UsuarioNotFoundException;
import com.ecommerce_api.ecommerce.Service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioDto criarUsuario(HttpServletRequest request, @RequestBody CriarUsuarioDto dto)  {
        //Usuario usuario = getUsuarioSession(request);
        return usuarioService.criarUsuario(dto);
    }

    @PutMapping("{id}")
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioDto editarUsuario(HttpServletRequest request, @PathVariable Long id,
                                    @RequestBody EditarUsuarioDto dto) throws UsuarioNotFoundException {
        //Usuario usuario = getUsuarioSession(request);
        return usuarioService.editarUsuario(id, dto);
    }

    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public UsuarioDto obterUsuarioPorId(HttpServletRequest request, @PathVariable Long id) throws UsuarioNotFoundException {
        return usuarioService.obterUsuarioPorId(id);
    }

    @GetMapping
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.OK)
    public PaginacaoResponse listarUsuarios(
            HttpServletRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) Boolean ativo) {
        return usuarioService.listarUsuarios(page, size, nome, email, ativo);
    }

    @DeleteMapping("{id}")
    //@PreAuthorize("hasAuthority('MENU_ADM')")
    @ResponseStatus(HttpStatus.OK)
    public void deletarUsuario(HttpServletRequest request, @PathVariable Long id) throws UsuarioNotFoundException {
        usuarioService.deletarUsuario(id);
    }
}
