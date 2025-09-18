package br.com.projetosustentaecoacao.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ✅ O ID deve ser Long, não String

    private String nomeCompleto;
    private String cpf;
    private String email;

    // Construtor padrão (necessário para JPA)
    public Pessoa() {
    }

    // Construtor parametrizado
    public Pessoa(String nomeCompleto, String cpf, String email) {
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // POLIMORFISMO - método sobrescrito
    @Override
    public String toString() {
        return "Nome: " + nomeCompleto + " | CPF: " + cpf + " | Email: " + email;
    }
}
