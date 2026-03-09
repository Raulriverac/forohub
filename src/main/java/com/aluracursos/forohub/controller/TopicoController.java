package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.domain.topico.Topico;
import com.aluracursos.forohub.repository.TopicoRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    // LISTAR TODOS LOS TOPICOS
    @GetMapping
    public Page<Topico> listarTopicos(Pageable pageable){
        Pageable paginacion = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by("fechaCreacion").descending()
        );

        return repository.findAll(paginacion);
    }

    // BUSCAR TOPICO POR ID
    @GetMapping("/{id}")
    public Optional<Topico> obtenerTopico(@PathVariable Long id){
        return repository.findById(id);
    }

    // CREAR TOPICO
    @PostMapping
    public Topico registrarTopico(@RequestBody Topico topico){

        if(repository.existsByTituloAndMensaje(topico.getTitulo(), topico.getMensaje())){
            throw new RuntimeException("Tópico duplicado");
        }

        topico.setFechaCreacion(LocalDateTime.now());

        return repository.save(topico);
    }

    // ACTUALIZAR TOPICO
    @PutMapping("/{id}")
    public Topico actualizarTopico(@PathVariable Long id, @RequestBody Topico datos){

        Topico topico = repository.findById(id).orElseThrow();

        topico.setTitulo(datos.getTitulo());
        topico.setMensaje(datos.getMensaje());
        topico.setAutor(datos.getAutor());
        topico.setCurso(datos.getCurso());

        return repository.save(topico);
    }

    // ELIMINAR TOPICO
    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id){
        repository.deleteById(id);
    }

}