package br.com.petshop.petshop.entity;

import org.springframework.web.jsf.FacesContextUtils;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Animal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idAnimel;

    @Column(nullable = false, length = 50)
    private String nomeAnimal;
    
    @Column(nullable = false, length = 20)
    private String especieAnimal;

    @Column(nullable = false, length = 20)
    private String racaAnimal;

    @Column(nullable = false, length = 10) 
    private String porteAnimal;

    @Column(nullable = false, length = 6)
    private Double pesoAnimal;
}
