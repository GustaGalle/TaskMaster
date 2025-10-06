package com.exemplo.tarefas.service;

import com.exemplo.tarefas.model.Tarefa;
import com.exemplo.tarefas.model.Usuario;
import com.exemplo.tarefas.dto.TarefaRequestDTO;
import com.exemplo.tarefas.dto.TarefaResponseDTO;
import com.exemplo.tarefas.repository.TarefaRepository;
import com.exemplo.tarefas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private TarefaResponseDTO toResponseDTO(Tarefa tarefa) {
        TarefaResponseDTO dto = new TarefaResponseDTO();
        dto.setId(tarefa.getId());
        dto.setTitulo(tarefa.getTitulo());
        dto.setCategoria(tarefa.getCategoria());
        dto.setDataLimite(tarefa.getDataLimite());
        dto.setDataCriacao(tarefa.getDataCriacao());
        dto.setUsuarioId(tarefa.getUsuario().getId());
        return dto;
    }

    public TarefaResponseDTO criarTarefa(TarefaRequestDTO requestDTO) {
        Usuario usuario = usuarioRepository.findById(requestDTO.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Tarefa tarefa = new Tarefa(
                requestDTO.getTitulo(),
                requestDTO.getDescricao(),
                requestDTO.getCategoria(),
                requestDTO.getDataLimite(),
                usuario
        );

        Tarefa tarefaSalva = tarefaRepository.save(tarefa);
        return toResponseDTO(tarefaSalva);
    }

    public TarefaResponseDTO atualizarTarefa(Long id, TarefaRequestDTO requestDTO) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        Usuario usuario = usuarioRepository.findById(requestDTO.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        tarefa.setTitulo(requestDTO.getTitulo());
        tarefa.setDescricao(requestDTO.getDescricao());
        tarefa.setCategoria(requestDTO.getCategoria());
        tarefa.setDataLimite(requestDTO.getDataLimite());
        tarefa.setUsuario(usuario);

        Tarefa tarefaAtualizada = tarefaRepository.save(tarefa);
        return toResponseDTO(tarefaAtualizada);
    }

    public void excluirTarefa(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new RuntimeException("Tarefa não encontrada");
        }
        tarefaRepository.deleteById(id);
    }

    public List<TarefaResponseDTO> listarTarefas() {
        return tarefaRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public TarefaResponseDTO buscarTarefaPorId(Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
        return toResponseDTO(tarefa);
    }

    public List<TarefaResponseDTO> listarTarefasPorUsuario(Long usuarioId) {
        return tarefaRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

}
