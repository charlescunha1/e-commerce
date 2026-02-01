package com.ecommerce_api.ecommerce.Service;

import com.ecommerce_api.ecommerce.Dto.PaginacaoResponse;
import com.ecommerce_api.ecommerce.Dto.Usuario.CriarUsuarioDto;
import com.ecommerce_api.ecommerce.Dto.Usuario.EditarUsuarioDto;
import com.ecommerce_api.ecommerce.Dto.Usuario.UsuarioDto;
import com.ecommerce_api.ecommerce.Entity.Usuario;
import com.ecommerce_api.ecommerce.Repository.UsuarioRepository;
import com.ecommerce_api.ecommerce.Service.Exception.Usuario.UsuarioNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.repository = usuarioRepository;
    }

    public UsuarioDto criarUsuario(CriarUsuarioDto dto) {
        Usuario usuario = dto.toEntity();
        usuario.setDataInclusao(LocalDateTime.now());
        //usuario.setIdUsuarioInclusao();

        return UsuarioDto.fromEntity(repository.save(usuario));
    }

    public UsuarioDto editarUsuario(Long id, EditarUsuarioDto dto) throws UsuarioNotFoundException {
        Usuario usuario = repository.findById(id).orElseThrow(UsuarioNotFoundException::new);
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());
        usuario.setRole(dto.role());
        usuario.setCpf(dto.cpf());
        usuario.setTelefone(dto.telefone());
        usuario.setAtivo(dto.ativo());
        usuario.setDataAtualizacao(LocalDateTime.now());

        return UsuarioDto.fromEntity(repository.save(usuario));
    }

    public UsuarioDto obterUsuarioPorId(Long id) throws UsuarioNotFoundException {
        return UsuarioDto.fromEntity(repository.findById(id).orElseThrow(UsuarioNotFoundException::new));
    }

    public PaginacaoResponse listarUsuarios(int page, int size, String nome, String email, Boolean ativo) {
        var pageable = PageRequest.of(page, size);
        Page<Usuario> usuariosPaginados = repository.findByFilters(nome, email, ativo, pageable);
        List<UsuarioDto> usuarios = usuariosPaginados.map(UsuarioDto::fromEntity).toList();

        return new PaginacaoResponse<>(usuarios, usuariosPaginados.getTotalElements());
    }

    public void deletarUsuario(Long id) throws UsuarioNotFoundException {
        Usuario usuario = repository.findById(id).orElseThrow(UsuarioNotFoundException::new);
        repository.delete(usuario);
    }
}
