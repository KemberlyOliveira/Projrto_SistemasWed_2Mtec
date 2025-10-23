package br.com.projetopredio.predio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Predio {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// mudei isso: @GeneratedValue(strategy = GenerationType.AUTO) -->{estava funcionanado mas estava duplicando quando editado} para issso: @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPredio;

    @Column(nullable = false, length = 30)
    private String enderecoPredio;

    @Column(nullable = false, length = 50)
    private String cidadePredio;

    @Column(nullable = false, length = 100)
    private Integer nrandarePredio;

    public Predio() {
    }

    public Predio(Integer idPredio, String enderecoPredio, String cidadePredio, Integer nrandarePredio) {
        this.idPredio = idPredio;
        this.enderecoPredio = enderecoPredio;
        this.cidadePredio = cidadePredio;
        this.nrandarePredio = nrandarePredio;
    }

    public Integer getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Integer idPredio) {
        this.idPredio = idPredio;
    }

    public String getEnderecoPredio() {
        return enderecoPredio;
    }

    public void setEnderecoPredio(String enderecoPredio) {
        this.enderecoPredio = enderecoPredio;
    }

    public String getCidadePredio() {
        return cidadePredio;
    }

    public void setCidadePredio(String cidadePredio) {
        this.cidadePredio = cidadePredio;
    }

    public Integer getNrandarePredio() {
        return nrandarePredio;
    }

    public void setNrandarePredio(Integer nrandarePredio) {
        this.nrandarePredio = nrandarePredio;
    }

}
