package com.well.cadastros.controller;


import com.well.cadastros.model.Proprietario;
import com.well.cadastros.repository.ProprietarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {

    private final ProprietarioRepository repository;

    public ProprietarioController(ProprietarioRepository repository) {
        this.repository = repository;
    }

    // Listar todos
    @GetMapping
    public List<Proprietario> listarTodos() {
        return repository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Proprietario> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar novo
    @PostMapping
    public Proprietario criar(@RequestBody Proprietario proprietario) {
        return repository.save(proprietario);
    }

    // Atualizar existente
    @PutMapping("/{id}")
    public ResponseEntity<Proprietario> atualizar(@PathVariable Long id,
                                                  @RequestBody Proprietario proprietario) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNome(proprietario.getNome());
                    existing.setEmail(proprietario.getEmail());
                    existing.setTelefone(proprietario.getTelefone());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(existing -> {
                    repository.delete(existing);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}