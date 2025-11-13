package br.com.eteweb.etecweb.dto;

public class AlunoTelefone {
    private String nomeAluno;
    private String telefineAluno;

    public AlunoTelefone(String nomeAluno, String telefineAluno) {
        this.nomeAluno = nomeAluno;
        this.telefineAluno = telefineAluno;
    }
    public String getNomeAluno() {
        return nomeAluno;
    }
    public String getTelefineAluno() {
        return telefineAluno;
    }

    
    
}
