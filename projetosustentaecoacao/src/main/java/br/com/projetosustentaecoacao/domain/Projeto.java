package br.com.projetosustentaecoacao.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.*;

@Entity
public class Projeto implements Comparable<Projeto> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeProjeto;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataTerminoPrevista;

    @ManyToOne
    private Usuario gerenteResponsavel;

    @ManyToMany
    private List<Usuario> membrosEquipe = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private StatusProjeto status;

    // Construtor padrão
    public Projeto() {}

    // Construtor parametrizado
    public Projeto(String nomeProjeto, String descricao, LocalDate dataInicio,
                   LocalDate dataTerminoPrevista, Usuario gerenteResponsavel) {
        this.nomeProjeto = nomeProjeto;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTerminoPrevista = dataTerminoPrevista;
        this.status = StatusProjeto.PLANEJADO;
        this.gerenteResponsavel = gerenteResponsavel;

        if (gerenteResponsavel != null) {
            membrosEquipe.add(gerenteResponsavel);
            gerenteResponsavel.adicionarProjeto(this);
        }
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getNomeProjeto() { return nomeProjeto; }
    public void setNomeProjeto(String nomeProjeto) { this.nomeProjeto = nomeProjeto; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }

    public LocalDate getDataTerminoPrevista() { return dataTerminoPrevista; }
    public void setDataTerminoPrevista(LocalDate dataTerminoPrevista) { this.dataTerminoPrevista = dataTerminoPrevista; }

    public StatusProjeto getStatus() { return status; }
    public void setStatus(StatusProjeto status) { this.status = status; }

    public Usuario getGerenteResponsavel() { return gerenteResponsavel; }
    public void setGerenteResponsavel(Usuario gerenteResponsavel) { this.gerenteResponsavel = gerenteResponsavel; }

    public List<Usuario> getMembrosEquipe() { return membrosEquipe; }

    @Override
    public int compareTo(Projeto outro) {
        return this.nomeProjeto.compareTo(outro.nomeProjeto);
    }

    // Métodos de negócio
    public void adicionarMembro(Usuario usuario) {
        if (!membrosEquipe.contains(usuario)) {
            membrosEquipe.add(usuario);
            usuario.adicionarProjeto(this);
        }
    }

    public void removerMembro(Usuario usuario) {
        if (usuario.equals(gerenteResponsavel)) return;
        membrosEquipe.remove(usuario);
    }

    public void iniciarProjeto() {
        if (status == StatusProjeto.PLANEJADO) {
            status = StatusProjeto.EM_ANDAMENTO;
        }
    }

    public void concluirProjeto() {
        if (status == StatusProjeto.EM_ANDAMENTO) {
            status = StatusProjeto.CONCLUIDO;
        }
    }

    public void cancelarProjeto() {
        if (status != StatusProjeto.CONCLUIDO) {
            status = StatusProjeto.CANCELADO;
        }
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Projeto: " + nomeProjeto +
               "\nDescrição: " + descricao +
               "\nStatus: " + status +
               "\nInício: " + dataInicio.format(formatter) +
               "\nPrevisão: " + dataTerminoPrevista.format(formatter) +
               "\nGerente: " + gerenteResponsavel.getNomeCompleto() +
               "\nMembros: " + membrosEquipe.size();
    }
}
