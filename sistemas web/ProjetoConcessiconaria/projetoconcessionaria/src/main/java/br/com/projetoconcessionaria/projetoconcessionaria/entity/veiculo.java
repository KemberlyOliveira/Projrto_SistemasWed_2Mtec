package br.com.projetoconcessionaria.projetoconcessionaria.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 

public class veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idVeiculo;

    @Column(nullable = false, length = 20)
    private String marcaVeiculo;
    
    @Column(nullable = false, length = 20)
    private String modeloVeiculo;

    @Column(nullable = false, length = 20)
    private String tipoVeiculo;

    @Column(nullable = false, length = 20) 
    private String corVeiculo;

  
    private Integer anoVeiculo;


    public veiculo (){

    }

    public veiculo (String marcaVeiculo, String modeloVeiculo, String tipoVeiculo, String corVeiculo, Integer anoVeiculo, Integer idVeiculo){
        this.idVeiculo = idVeiculo;
        this.marcaVeiculo = marcaVeiculo;
        this.modeloVeiculo = modeloVeiculo;
        this.tipoVeiculo = tipoVeiculo;
        this.corVeiculo = corVeiculo;
        this.anoVeiculo = anoVeiculo;
    }
        public Integer getidVeiculo() {
            return idVeiculo;
        }
  
        public void setidVeiculo(Integer idAlidVeiculouno) {
            this.idVeiculo = idVeiculo;
        }

        public String getmarcaVeiculo() {
            return marcaVeiculo;
        }
      
        public void setmarcaVeiculo(String marcaVeiculo) {
            this.marcaVeiculo = marcaVeiculo;
        }

        public String getmodeloVeiculo() {
            return modeloVeiculo;
        }
      
        public void setmodeloVeiculo(String modeloVeiculo) {
            this.modeloVeiculo = modeloVeiculo;
        }

        public String gettipoVeiculo() {
            return tipoVeiculo;
        }
      
        public void settipoVeiculo(String tipoVeiculo) {
            this.tipoVeiculo = tipoVeiculo;
        }

        public String getcorVeiculo() {
            return corVeiculo;
        }
      
        public void setcorVeiculo(String corVeiculo) {
            this.corVeiculo = corVeiculo;
        }

        public Integer getanoVeiculo() {
            return anoVeiculo;
        }
  
        public void setanoVeiculo(Integer anoVeiculo) {
            this.anoVeiculo = anoVeiculo;
        }



}

