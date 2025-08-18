package com.example.ProyectoReto.service;


import com.example.ProyectoReto.model.Topico;
import com.example.ProyectoReto.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TopicoService {

    @Autowired
    TopicoRepository repository;



    public Topico crearTopico(Topico topico){
        if(repository.existsByTitulo(topico.getTitulo())){
            throw new IllegalArgumentException("Ya existe un tópico con este título");
        }
        topico.setFechaDeCreacion(LocalDateTime.now());
        return repository.save(topico);
    }
}
