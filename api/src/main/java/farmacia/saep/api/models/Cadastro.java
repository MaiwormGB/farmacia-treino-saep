package farmacia.saep.api.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cadastro")

public class Cadastro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_cadastro") 
    private int id;
    
    @Column(name="nome") 
    private String nome;
    
    @Column(name="senha") 
    private String senha;

    @Column(name="cpf") 
    private String cpf;

    @Column(name="contato") 
    private String contato;

    @Column(name="adm") 
    private Boolean adm;

    public Cadastro() {}

    public Cadastro(String nome, String senha, String cpf, String contato,
    Boolean adm){
        this.nome = nome;
        this.senha = senha;
        this.cpf = cpf;
        this.contato = contato;
        this.adm = adm;
    
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public Boolean getAdm() {
        return adm;
    }

    public void setAdm(Boolean adm) {
        this.adm = adm;
    }

    

}

