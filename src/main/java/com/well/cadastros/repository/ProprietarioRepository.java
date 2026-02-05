package com.well.cadastros.repository;


import com.well.cadastros.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {

    @Query("SELECT p FROM Proprietario p LEFT JOIN FETCH p.veiculos WHERE p.id = :id")
    Optional<Proprietario> findByIdComVeiculos(@Param("id") Long id);
    Proprietario findByEmail(String email);
    Proprietario findByNome(String nome);
}

/*import com.well.cadastros.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {

    // Você pode adicionar consultas personalizadas aqui, por exemplo:
    Proprietario findByEmail(String email);
    Proprietario findByNome(String nome);

}*/
