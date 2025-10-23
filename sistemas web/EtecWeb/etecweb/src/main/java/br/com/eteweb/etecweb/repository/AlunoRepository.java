package br.com.eteweb.etecweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.eteweb.etecweb.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer>{
    /*é só acabo                                                 /\
     * pq o integer? topo da chave primaria                 esse ||
     * é para erdar os metodos da jpa
    */
}