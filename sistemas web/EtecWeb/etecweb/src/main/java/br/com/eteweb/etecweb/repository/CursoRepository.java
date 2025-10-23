package br.com.eteweb.etecweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.eteweb.etecweb.entity.Curso;

public interface CursoRepository extends JpaRepository<Curso, Integer>{

}