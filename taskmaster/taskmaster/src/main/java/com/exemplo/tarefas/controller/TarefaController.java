package com.exemplo.tarefas.controller;

import com.exemplo.tarefas.dto.TarefaRequestDTO;
import com.exemplo.tarefas.dto.TarefaResponseDTO;
import com.exemplo.tarefas.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaResponseDTO> criarTarefa(@RequestBody TarefaRequestDTO requestDTO) {
        return ResponseEntity.ok(tarefaService.criarTarefa(requestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> atualizarTarefa(
            @PathVariable Long id,
            @RequestBody TarefaRequestDTO requestDTO) {
        return ResponseEntity.ok(tarefaService.atualizarTarefa(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirTarefa(@PathVariable Long id) {
        tarefaService.excluirTarefa(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefas() {
        return ResponseEntity.ok(tarefaService.listarTarefas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> buscarTarefaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.buscarTarefaPorId(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<TarefaResponseDTO>> listarTarefasPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(tarefaService.listarTarefasPorUsuario(usuarioId));
    }
}
