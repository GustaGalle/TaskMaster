package com.exemplo.tarefas.config;

import com.exemplo.tarefas.model.Tarefa;
import com.exemplo.tarefas.model.Usuario;
import com.exemplo.tarefas.repository.TarefaRepository;
import com.exemplo.tarefas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        // Criar usuário exemplo
        Usuario usuario = new Usuario();
        usuario.setNome("Gustavo");
        usuarioRepository.save(usuario);

        // Criar lista de tarefas
        List<Tarefa> tarefas = List.of(
                criarTarefa("Estudar Spring Boot", "Aprender a criar APIs REST com Spring", "Estudos", 7, usuario),
                criarTarefa("Fazer compras", "Comprar comida", "Casa", 2, usuario),
                criarTarefa("Reunião com equipe", "Planejamento do próximo sprint", "Faculdade", 1, usuario)
        );

        // 3Salvar todas as tarefas no banco
        tarefaRepository.saveAll(tarefas);

        System.out.println("✅ 3 tarefas criadas automaticamente!");
    }


    private Tarefa criarTarefa(String titulo, String descricao, String categoria, int diasParaLimite, Usuario usuario) {
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(titulo);
        tarefa.setDescricao(descricao);
        tarefa.setCategoria(categoria);
        tarefa.setDataLimite(LocalDateTime.now().plusDays(diasParaLimite));
        tarefa.setUsuario(usuario); // associa o usuário
        return tarefa;
    }
}
