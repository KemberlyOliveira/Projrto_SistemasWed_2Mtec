package br.com.eteweb.etecweb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.eteweb.etecweb.dto.AlunoTelefone;
import br.com.eteweb.etecweb.entity.Aluno;
import br.com.eteweb.etecweb.repository.AlunoRepository;

@Service
public class AlunoService {
    
    // ingeção de depemdencia do repositorio de alunos
    @Autowired
    private AlunoRepository alunoRepository;

    // metodo para salvar um aluno
    public Aluno save(Aluno aluno){
        return alunoRepository.save(aluno);
    }
    
    // metodo para listar todos os alunos
    public List<Aluno> findAll(){
        return alunoRepository.findAll();
    }

    //metodo pera esculir um aluno pelo id
    public void deleteById(Integer idAluno){
        alunoRepository.deleteById(idAluno);
    }

    // metodo para buscar o aluno pelo id
    public Aluno findById(Integer idAluno) {
        return alunoRepository.findById(idAluno).orElse(null);
    }

    //Metodo para buscar nome e telefone dos alunos
    public List<AlunoTelefone> buscarAlunoTelefones(){
        return alunoRepository.buscarNomesETelefones();
    }
}