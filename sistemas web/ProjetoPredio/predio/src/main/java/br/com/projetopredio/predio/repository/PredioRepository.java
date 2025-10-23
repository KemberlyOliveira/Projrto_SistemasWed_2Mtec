package br.com.projetopredio.predio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.projetopredio.predio.entity.Predio;

@Repository
public interface PredioRepository extends JpaRepository<Predio, Integer> {

}