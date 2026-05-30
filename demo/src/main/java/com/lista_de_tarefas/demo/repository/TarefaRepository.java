package com.lista_de_tarefas.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lista_de_tarefas.demo.model.Tarefa;


public interface TarefaRepository extends JpaRepository<Tarefa, Integer> {

    
    
    
}
