package com.well.cadastros.controller;


import com.well.cadastros.dto.ProprietarioDTO;

import com.well.cadastros.model.Proprietario;
import com.well.cadastros.service.ProprietarioService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {

    private final ProprietarioService service;
    private final ModelMapper modelMapper;

    public ProprietarioController(ProprietarioService service, ModelMapper modelMapper) {
        this.service = service;
        this.modelMapper = modelMapper;
    }

    @GetMapping
    public List<ProprietarioDTO> listar() {
        return service.listar().stream()
                .map(p -> modelMapper.map(p, ProprietarioDTO.class))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ProprietarioDTO criar(@RequestBody ProprietarioDTO dto) {
        Proprietario proprietario = modelMapper.map(dto, Proprietario.class);
        Proprietario salvo = service.salvar(proprietario);
        return modelMapper.map(salvo, ProprietarioDTO.class);
    }

    @GetMapping("/{id}")
    public ProprietarioDTO buscar(@PathVariable Long id) {
        Proprietario proprietario = service.buscarPorId(id);
        return modelMapper.map(proprietario, ProprietarioDTO.class);
    }

    @PutMapping("/{id}")
    public ProprietarioDTO atualizar(@PathVariable Long id, @RequestBody ProprietarioDTO dto) {
        Proprietario proprietario = modelMapper.map(dto, Proprietario.class);
        proprietario.setId(id);
        Proprietario atualizado = service.salvar(proprietario);
        return modelMapper.map(atualizado, ProprietarioDTO.class);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
/*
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
}*/
