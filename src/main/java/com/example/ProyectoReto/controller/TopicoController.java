package com.example.ProyectoReto.controller;


import com.example.ProyectoReto.dto.ActualizarTopico;
import com.example.ProyectoReto.model.Topico;
import com.example.ProyectoReto.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;


    @PostMapping
    public ResponseEntity<Topico> crearTopico(@RequestBody @Valid Topico topico){
        Topico nuevoTopico = service.crearTopico(topico);
        return ResponseEntity.ok(nuevoTopico);
    }

    @GetMapping("/listar")
    public Page<Topico> listarTopico(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size){
        Pageable pageable = PageRequest.of(page , size, Sort.by("fechaDeCreacion").ascending());
        return service.listarTopicos(pageable);
    }


    @GetMapping("/{id}")
    public ResponseEntity <Topico> obtenerPorId(@PathVariable Long id){
         Topico topico = service.listarPorId(id);
         return ResponseEntity.ok(topico);
    }


    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<ActualizarTopico> actualizar (@RequestBody ActualizarTopico actualizarTopico){
        var topico = service.actualizarTopicoo(actualizarTopico);
        return ResponseEntity.ok(topico);
    }


    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }





}
