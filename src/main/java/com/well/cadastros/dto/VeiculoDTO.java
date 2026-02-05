package com.well.cadastros.dto;

import java.time.LocalDate;

public class VeiculoDTO {
    private Long id;
    private String marca;
    private String modelo;
    private Integer anoFabricacao;
    private LocalDate proximaTrocaOleo;
    private Integer quilometragemMotor;
    private Long proprietarioId;

    public VeiculoDTO() {
    }

    public VeiculoDTO(Long id, String marca, String modelo, Integer anoFabricacao, LocalDate proximaTrocaOleo, Integer quilometragemMotor, Long proprietarioId) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.proximaTrocaOleo = proximaTrocaOleo;
        this.quilometragemMotor = quilometragemMotor;
        this.proprietarioId = proprietarioId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(Integer anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public LocalDate getProximaTrocaOleo() {
        return proximaTrocaOleo;
    }

    public void setProximaTrocaOleo(LocalDate proximaTrocaOleo) {
        this.proximaTrocaOleo = proximaTrocaOleo;
    }

    public Integer getQuilometragemMotor() {
        return quilometragemMotor;
    }

    public void setQuilometragemMotor(Integer quilometragemMotor) {
        this.quilometragemMotor = quilometragemMotor;
    }

    public Long getProprietarioId() {
        return proprietarioId;
    }

    public void setProprietarioId(Long proprietarioId) {
        this.proprietarioId = proprietarioId;
    }
}
