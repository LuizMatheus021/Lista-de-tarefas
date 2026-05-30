package com.lista_de_tarefas.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lista_de_tarefas.demo.model.Tarefa;
import com.lista_de_tarefas.demo.repository.TarefaRepository;

@Service
public class TarefaService {
    @Autowired
    private TarefaRepository tarefaRepository;

    //Create
    public Tarefa salvar(Tarefa tarefa){
        return tarefaRepository.save(tarefa);
    }

    //Read - BuscarTodos
    public List<Tarefa> buscarTodos(){
        return tarefaRepository.findAll();
    }

    //Read - Buscar Por ID
    public Tarefa buscarPorId(Integer id){
        return tarefaRepository.findById(id).orElseThrow();
    }

    //Update
    public Tarefa atualizar(Integer id, Tarefa novaTarefa ){
        Tarefa tarefa = buscarPorId(id);
        tarefa.setDescricao(novaTarefa.getDescricao());
        tarefa.setTitulo(novaTarefa.getTitulo());
        tarefa.setStatus(novaTarefa.getStatus());
        return tarefaRepository.save(tarefa);
    }

    //Delete
    public void deletar(Integer id){
        tarefaRepository.deleteById(id);
    }


    
}
