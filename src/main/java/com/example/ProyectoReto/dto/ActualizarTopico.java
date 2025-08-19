package com.example.ProyectoReto.dto;

import com.example.ProyectoReto.model.Topico;

public record ActualizarTopico(Long id,
                               String titulo,
                               String mensaje,
                               String estatus,
                               String autor,
                               String curso) {

    public ActualizarTopico (Topico topico){
        this (
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getEstatus(),
                topico.getAutor(),
                topico.getAutor()
        );
    }
}
