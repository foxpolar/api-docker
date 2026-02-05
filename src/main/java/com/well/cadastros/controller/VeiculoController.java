package com.well.cadastros.controller;

import com.well.cadastros.dto.VeiculoDTO;
import com.well.cadastros.model.Veiculo;
import com.well.cadastros.service.VeiculoService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoService service;
    private final ModelMapper modelMapper;

    public VeiculoController(VeiculoService service, ModelMapper modelMapper) {
        this.service = service;
        this.modelMapper = modelMapper;
    }

    @GetMapping
    public List<VeiculoDTO> listar() {
        return service.listar().stream()
                .map(v -> modelMapper.map(v, VeiculoDTO.class))
                .collect(Collectors.toList());
    }

    @PostMapping("/{proprietarioId}")
    public VeiculoDTO criar(@PathVariable Long proprietarioId, @RequestBody VeiculoDTO dto) {
        Veiculo veiculo = modelMapper.map(dto, Veiculo.class);
        Veiculo salvo = service.salvar(veiculo, proprietarioId);
        return modelMapper.map(salvo, VeiculoDTO.class);
    }

    @GetMapping("/{id}")
    public VeiculoDTO buscar(@PathVariable Long id) {
        Veiculo veiculo = service.buscarPorId(id);
        return modelMapper.map(veiculo, VeiculoDTO.class);
    }

    @PutMapping("/{id}")
    public VeiculoDTO atualizar(@PathVariable Long id, @RequestBody VeiculoDTO dto) {
        Veiculo veiculo = modelMapper.map(dto, Veiculo.class);
        veiculo.setId(id);
        Veiculo atualizado = service.salvar(veiculo, dto.getProprietarioId());
        return modelMapper.map(atualizado, VeiculoDTO.class);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}

