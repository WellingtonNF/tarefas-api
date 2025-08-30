package com.example.tarefas.service;

import com.example.tarefas.entity.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaServiceImpl implements TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaServiceImpl(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    @Override
    public Tarefa salvar(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    @Override
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    @Override
    public Optional<Tarefa> buscarPorId(Long id) {
        return tarefaRepository.findById(id);
    }

    @Override
    public Tarefa atualizar(Long id, Tarefa tarefa) {
        return tarefaRepository.findById(id).map(t -> {
            t.setNome(tarefa.getNome());
            t.setDataEntrega(tarefa.getDataEntrega());
            t.setResponsavel(tarefa.getResponsavel());
            return tarefaRepository.save(t);
        }).orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));
    }

    @Override
    public void excluir(Long id) {
        tarefaRepository.deleteById(id);
    }
}
