package br.com.eteweb.etecweb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.eteweb.etecweb.entity.Cidade;
import br.com.eteweb.etecweb.repository.CidadeRepository;

@Service
public class CidadeService {
    
    @Autowired
    private CidadeRepository cidadeRepository;

    public Cidade save(Cidade cidade){
        return cidadeRepository.save(cidade);
    }

    public List<Cidade> findAll(){
        return cidadeRepository.findAll();
    }

    public void deleteById(Integer idCidade){
        cidadeRepository.deleteById(idCidade);
    }

    public Cidade findById(Integer idCidade) {
        return cidadeRepository.findById(idCidade).orElse(null);
    }

}