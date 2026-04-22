package farmacia.saep.api.models;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "medicamento")

public class Medicamento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_medicamento") 
    private int id;
    
    @Column(name="nome") 
    private String nome;
    
    @Column(name="lote") 
    private Long lote;

    @Column(name="validade") 
    private LocalDate validade;

    @Column(name="condicoes_armazenamento") 
    private String condicoesArmazenamento;

  
    public Medicamento() {}

    public Medicamento(String nome, Long lote , LocalDate validade, String condicoesArmazenamento){
        this.nome = nome;
        this.lote = lote;
        this.validade = validade;
        this.condicoesArmazenamento = condicoesArmazenamento;
    
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getLote() {
        return lote;
    }

    public void setLote(Long lote) {
        this.lote = lote;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public String getCondicoesArmazenamento() {
        return condicoesArmazenamento;
    }

    public void setCondicoesArmazenamento(String condicoesArmazenamento) {
        this.condicoesArmazenamento = condicoesArmazenamento;
    }

    

}

