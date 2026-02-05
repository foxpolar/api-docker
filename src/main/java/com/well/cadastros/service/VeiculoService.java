package com.well.cadastros.service;

import com.well.cadastros.model.Proprietario;
import com.well.cadastros.model.Veiculo;
import com.well.cadastros.repository.ProprietarioRepository;
import com.well.cadastros.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final ProprietarioRepository proprietarioRepository;

    public VeiculoService(VeiculoRepository veiculoRepository, ProprietarioRepository proprietarioRepository) {
        this.veiculoRepository = veiculoRepository;
        this.proprietarioRepository = proprietarioRepository;
    }

    public List<Veiculo> listar() {
        return veiculoRepository.findAll();
    }

    public Veiculo salvar(Veiculo veiculo, Long proprietarioId) {
        Proprietario proprietario = proprietarioRepository.findById(proprietarioId).orElseThrow();
        veiculo.setProprietario(proprietario);
        return veiculoRepository.save(veiculo);
    }

    public Veiculo buscarPorId(Long id) {
        return veiculoRepository.findById(id).orElseThrow();
    }

    public void deletar(Long id) {
        veiculoRepository.deleteById(id);
    }
}
