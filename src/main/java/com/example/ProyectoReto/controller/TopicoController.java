package com.example.ProyectoReto.controller;


import com.example.ProyectoReto.model.Topico;
import com.example.ProyectoReto.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;


    @PostMapping
    public ResponseEntity<Topico> crearTopico(@RequestBody @Valid Topico topico){
        System.out.println("Recibido: " + topico);
        Topico nuevoTopico = service.crearTopico(topico);
        return ResponseEntity.ok(nuevoTopico);
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }


}
