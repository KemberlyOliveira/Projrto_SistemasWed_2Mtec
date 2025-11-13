package br.com.eteweb.etecweb.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.eteweb.etecweb.dto.AlunoTelefone;
import br.com.eteweb.etecweb.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer>{
     
    //listar nome e telefone de alnos
    @Query("SELECT new br.com.eteweb.etecweb.dto.AlunoTelefone(a.nomeAluno, a.telefoneAluno) FROM Aluno a")
    List<AlunoTelefone> buscarNomesETelefones();
}