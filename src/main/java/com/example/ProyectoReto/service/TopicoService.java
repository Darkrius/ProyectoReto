package com.example.ProyectoReto.service;


import com.example.ProyectoReto.dto.ActualizarTopico;
import com.example.ProyectoReto.model.Topico;
import com.example.ProyectoReto.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    public Page<Topico> listarTopicos(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Topico listarPorId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Topico no encontrado" + id));
    }


  @Transactional
    public ActualizarTopico actualizarTopicoo( ActualizarTopico actualizar){
        Topico topico = repository.getReferenceById(actualizar.id());
        if (actualizar.titulo() != null){
            topico.setTitulo(actualizar.titulo());
        }
      if (actualizar.mensaje() != null){
          topico.setMensaje(actualizar.mensaje());
      }
      if (actualizar.estatus() != null){
          topico.setEstatus(actualizar.estatus());
      }
      if (actualizar.autor() != null){
          topico.setAutor(actualizar.autor());
      }
      if (actualizar.curso() != null){
          topico.setCurso(actualizar.curso());
      }
        return new ActualizarTopico(topico);
  }


  @Transactional
    public void eliminar(Long id){
        Topico topico = repository.getReferenceById(id);
        topico.eliminar();
  }

}
