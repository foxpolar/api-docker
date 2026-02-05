package com.well.cadastros.model;

import com.well.cadastros.enumerate.Marca;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Entity
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Marca marca;

    private String modelo;
    private Integer anoFabricacao;
    private LocalDate proximaTrocaOleo;
    private Integer quilometragemMotor;

    @ManyToOne
    @JoinColumn(name = "proprietario_id")
    private Proprietario proprietario;

    public void setId(Long id) {
        this.id = id;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnoFabricacao(Integer anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public void setProximaTrocaOleo(LocalDate proximaTrocaOleo) {
        this.proximaTrocaOleo = proximaTrocaOleo;
    }

    public void setQuilometragemMotor(Integer quilometragemMotor) {
        this.quilometragemMotor = quilometragemMotor;
    }

    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }
}
