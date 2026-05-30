package com.lista_de_tarefas.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lista_de_tarefas.demo.Service.TarefaService;
import com.lista_de_tarefas.demo.model.Tarefa;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public Tarefa salvar(@RequestBody Tarefa tarefa){
        return tarefaService.salvar(tarefa);
    }

    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Integer id){
        return tarefaService.buscarPorId(id);
    }

    @GetMapping
    public List <Tarefa> buscarTodos(){
        return tarefaService.buscarTodos();
    }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Integer id, Tarefa atualizarTarefa){
        Tarefa tarefa = buscarPorId(id);
        tarefa.setDescricao(atualizarTarefa.getDescricao());
        tarefa.setStatus(atualizarTarefa.getStatus());
        tarefa.setTitulo(atualizarTarefa.getTitulo());
        return tarefaService.salvar(tarefa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id ){
        tarefaService.deletar(id);
    }

    


    
}
