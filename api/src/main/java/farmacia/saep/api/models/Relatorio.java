package farmacia.saep.api.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "relatorio")

public class Relatorio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_relatorio") 
    private int id;
    
    @Column(name="data_emissao") 
    private LocalDate dataEmissao;
    
    @Column(name="alteracoes") 
    private String alteracoes;

    @ManyToOne
    @JoinColumn(name = "id_medicamento", nullable = false)
    private Medicamento idMedicamento;

    @ManyToOne
    @JoinColumn(name = "id_cadastro", nullable = false)
    private Cadastro idCadastro;


    public Relatorio() {}

    public Relatorio(LocalDate dataEmissao, String alteracoes, Medicamento idMedicamento, Cadastro idCadastro){
        this.dataEmissao = dataEmissao;
        this.alteracoes = alteracoes;
        this.idMedicamento = idMedicamento;
        this.idCadastro = idCadastro;
    
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public String getAlteracoes() {
        return alteracoes;
    }

    public void setAlteracoes(String alteracoes) {
        this.alteracoes = alteracoes;
    }

    public Medicamento getIdMedicamento() {
        return idMedicamento;
    }

    public void setIdMedicamento(Medicamento idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    public Cadastro getIdCadastro() {
        return idCadastro;
    }

    public void setIdCadastro(Cadastro idCadastro) {
        this.idCadastro = idCadastro;
    }

    

}