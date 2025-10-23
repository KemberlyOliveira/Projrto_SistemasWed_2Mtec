package br.com.eteweb.etecweb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // com @ é uma anotacao
/* @Entity avisa que é um arquivo entity */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {

    private static final Curso id = null;

   // atributo
    @Id // chave primaria = id = identifica come ateibuto chave.
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idAluno;

    @Column(nullable = false, length = 40)
    private String nomeAluno;

    @Column(nullable = false, length = 11)
    private String cpfAluno; 

    @Column(nullable =  false, length = 30)
    private String enderecoAluno;

    @Column(nullable = false, length = 11)
    private String telefoneAluno;

    private String rmAluno;

    @ManyToOne
    @JoinColumn (name = "id-curso-fk")
    private Curso curso;
    
    @ManyToOne
    @JoinColumn (name = "id-cidade-fk")
    private Cidade cidade;
}