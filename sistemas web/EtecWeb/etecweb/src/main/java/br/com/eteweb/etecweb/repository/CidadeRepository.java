package br.com.eteweb.etecweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.eteweb.etecweb.entity.Cidade;

public interface CidadeRepository extends JpaRepository<Cidade, Integer>{
    
}