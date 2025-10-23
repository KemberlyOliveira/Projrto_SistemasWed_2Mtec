package br.com.eteweb.etecweb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cidade {
    
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private Integer idCidade;

    @Column(nullable = false, length = 200 )
    private String nomeCidade;
}