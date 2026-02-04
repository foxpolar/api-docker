package com.well.cadastros.service;

import com.well.cadastros.model.Proprietario;
import com.well.cadastros.repository.ProprietarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProprietarioService {

    private final ProprietarioRepository repository;

    public ProprietarioService(ProprietarioRepository repository) {
        this.repository = repository;
    }

    public List<Proprietario> listarTodos() {
        return repository.findAll();
    }

    public Proprietario salvar(Proprietario proprietario) {
        return repository.save(proprietario);
    }

    public Proprietario buscarPorEmail(String email) {
        return repository.findByEmail(email);
    }
}
