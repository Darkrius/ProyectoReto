package com.example.ProyectoReto.repository;


import com.example.ProyectoReto.model.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<Topico,Long> {
    boolean existsByTitulo(String titulo);


    Page<Topico> findByActivoTrue(Pageable pageable);

}
