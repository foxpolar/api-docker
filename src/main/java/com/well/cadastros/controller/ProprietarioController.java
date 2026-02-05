package com.well.cadastros.controller;


import com.well.cadastros.dto.ProprietarioDTO;
import com.well.cadastros.dto.VeiculoDTO;
import com.well.cadastros.model.Proprietario;
import com.well.cadastros.model.Veiculo;
import com.well.cadastros.service.ProprietarioService;
import com.well.cadastros.service.VeiculoService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {

    private final ProprietarioService proprietarioService;
    private final VeiculoService veiculoService;
    private final ModelMapper modelMapper;

    public ProprietarioController(ProprietarioService proprietarioService,
                                  VeiculoService veiculoService,
                                  ModelMapper modelMapper) {
        this.proprietarioService = proprietarioService;
        this.veiculoService = veiculoService;
        this.modelMapper = modelMapper;
    }

    @GetMapping
    public List<ProprietarioDTO> listar() {
        return proprietarioService.listar().stream()
                .map(p -> modelMapper.map(p, ProprietarioDTO.class))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ProprietarioDTO criar(@RequestBody ProprietarioDTO dto) {
        Proprietario proprietario = modelMapper.map(dto, Proprietario.class);
        Proprietario salvo = proprietarioService.salvar(proprietario);
        return modelMapper.map(salvo, ProprietarioDTO.class);
    }

    @GetMapping("/{id}")
    public ProprietarioDTO buscar(@PathVariable Long id) {
        Proprietario proprietario = proprietarioService.buscarPorId(id);
        return modelMapper.map(proprietario, ProprietarioDTO.class);
    }

    @PutMapping("/{id}")
    public ProprietarioDTO atualizar(@PathVariable Long id, @RequestBody ProprietarioDTO dto) {
        Proprietario proprietario = modelMapper.map(dto, Proprietario.class);
        proprietario.setId(id);
        Proprietario atualizado = proprietarioService.salvar(proprietario);
        return modelMapper.map(atualizado, ProprietarioDTO.class);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        proprietarioService.deletar(id);
    }

    // 🚀 Novo endpoint: adicionar veículo a um proprietário
    @PostMapping("/{id}/veiculos")
    public VeiculoDTO adicionarVeiculo(@PathVariable Long id, @RequestBody VeiculoDTO dto) {
        Veiculo veiculo = modelMapper.map(dto, Veiculo.class);
        Veiculo salvo = veiculoService.salvar(veiculo, id);
        return modelMapper.map(salvo, VeiculoDTO.class);
    }

    // 🚀 Listar veículos de um proprietário (com JOIN FETCH)
    @GetMapping("/{id}/veiculos")
    public List<VeiculoDTO> listarVeiculos(@PathVariable Long id) {
        Proprietario proprietario = proprietarioService.buscarPorIdComVeiculos(id);
        return proprietario.getVeiculos().stream()
                .map(v -> modelMapper.map(v, VeiculoDTO.class))
                .collect(Collectors.toList());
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
