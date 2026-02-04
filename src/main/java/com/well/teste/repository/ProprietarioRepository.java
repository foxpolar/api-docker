package com.well.teste.repository;

import com.well.teste.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {

    // Você pode adicionar consultas personalizadas aqui, por exemplo:
    Proprietario findByEmail(String email);
    Proprietario findByNome(String nome);

}
