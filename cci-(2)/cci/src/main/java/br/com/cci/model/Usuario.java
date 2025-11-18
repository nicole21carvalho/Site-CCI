package br.com.cci.model;

import java.io.Serializable;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario implements Serializable {
    @Id
    private String id; // CHAR(15) do MySQL (USU...)
    private String nome;
    private String email;
    private String senha;
    private String grupoNome; // Ex: "ADMIN" ou "EMPREENDEDORA"

    public Usuario() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getGrupoNome() { return grupoNome; }
    public void setGrupoNome(String grupoNome) { this.grupoNome = grupoNome; }

    // Método utilitário para segurança
    public Usuario withoutSenha() {
        this.senha = null;
        return this;
    }
}