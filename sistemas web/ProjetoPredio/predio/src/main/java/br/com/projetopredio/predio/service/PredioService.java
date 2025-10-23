package br.com.projetopredio.predio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projetopredio.predio.entity.Predio;
import br.com.projetopredio.predio.repository.PredioRepository;

@Service
public class PredioService {

    @Autowired
    private PredioRepository predioRepository;

    public Predio save(Predio predio) {
        return predioRepository.save(predio);
    }

    public List<Predio> findAll() {
        return predioRepository.findAll();
    }

    public void deleteById(Integer id) {
        predioRepository.deleteById(id);
    }

    // metodo para buscar o predio pelo id
    public Predio findById(Integer Id) {
        return predioRepository.findById(Id).orElse(null);
    }
}
