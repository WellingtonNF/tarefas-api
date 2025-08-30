package com.example.tarefas.service;

import com.example.tarefas.entity.Tarefa;
import java.util.List;
import java.util.Optional;

public interface TarefaService {
    Tarefa salvar(Tarefa tarefa);
    List<Tarefa> listarTodas();
    Optional<Tarefa> buscarPorId(Long id);
    Tarefa atualizar(Long id, Tarefa tarefa);
    void excluir(Long id);
}
