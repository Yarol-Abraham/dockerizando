package com.learning.docker.controller;

import com.learning.docker.entity.Nota;
import com.learning.docker.repository.NotaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notas")
public class NotaController {

    private final NotaRepository repo;

    public NotaController(NotaRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Nota> listar() { return repo.findAll(); }

    @PostMapping
    public Nota crear(@RequestBody Nota nota) { return repo.save(nota); }
}