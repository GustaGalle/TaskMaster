package com.exemplo.tarefas.service;

import com.exemplo.tarefas.dto.UsuarioRequest;
import com.exemplo.tarefas.dto.UsuarioResponse;
import com.exemplo.tarefas.model.Usuario;
import com.exemplo.tarefas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(u -> new UsuarioResponse(u.getId(), u.getNome()))
                .collect(Collectors.toList());
    }

    public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return new UsuarioResponse(usuario.getId(), usuario.getNome());
    }

    public UsuarioResponse criarUsuario(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario = usuarioRepository.save(usuario);
        return new UsuarioResponse(usuario.getId(), usuario.getNome());
    }

    public UsuarioResponse atualizarUsuario(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        usuario.setNome(request.getNome());
        usuario = usuarioRepository.save(usuario);
        return new UsuarioResponse(usuario.getId(), usuario.getNome());
    }

    public void deletarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}
