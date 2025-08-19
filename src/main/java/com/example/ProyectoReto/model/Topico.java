package com.example.ProyectoReto.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;



@Entity
@Table (name = "topico")
public class Topico {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Boolean activo = true;
    @Column(unique = true)
    private String titulo;
    private String mensaje;
    @Column(name = "fechadecreacion")
    private LocalDateTime fechaDeCreacion;
    private String estatus;
    private String autor;
    private String curso;

    public Topico(Topico topico) {
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDateTime getFechaDeCreacion() {
        return fechaDeCreacion;
    }

    public void setFechaDeCreacion(LocalDateTime fechaDeCreacion) {
        this.fechaDeCreacion = fechaDeCreacion;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }


    public Topico() {

    }

    public Topico(long id, Boolean activo, String titulo, String mensaje, LocalDateTime fechaDeCreacion, String estatus, String autor, String curso) {
        this.id = id;
        this.activo = activo;
        this.titulo = titulo;
        this.mensaje = mensaje;
        this.fechaDeCreacion = fechaDeCreacion;
        this.estatus = estatus;
        this.autor = autor;
        this.curso = curso;
    }

    public void eliminar() {
        this.activo = false;
    }
}
