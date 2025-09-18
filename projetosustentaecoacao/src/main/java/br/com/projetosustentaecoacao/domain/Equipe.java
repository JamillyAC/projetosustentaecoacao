package br.com.projetosustentaecoacao.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Equipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nomeEquipe;

    private String descricao;

    @ManyToMany
    @JoinTable(
        name = "equipe_usuario",
        joinColumns = @JoinColumn(name = "equipe_id"),
        inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    private List<Usuario> membros = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "lider_id")
    private Usuario lider;

    @ManyToMany
    @JoinTable(
        name = "equipe_projeto",
        joinColumns = @JoinColumn(name = "equipe_id"),
        inverseJoinColumns = @JoinColumn(name = "projeto_id")
    )
    private List<Projeto> projetosAssociados = new ArrayList<>();

    public Equipe() {}

    public Equipe(String nomeEquipe, String descricao, Usuario lider) {
        this.nomeEquipe = nomeEquipe;
        this.descricao = descricao;
        this.lider = lider;
        if (lider != null) {
            membros.add(lider);
        }
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getNomeEquipe() { return nomeEquipe; }
    public void setNomeEquipe(String nomeEquipe) { this.nomeEquipe = nomeEquipe; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Usuario> getMembros() { return membros; }
    public Usuario getLider() { return lider; }
    public void setLider(Usuario lider) { this.lider = lider; }
    public List<Projeto> getProjetosAssociados() { return projetosAssociados; }

    // Métodos de lógica
    public void adicionarMembro(Usuario usuario) {
        if (!membros.contains(usuario)) {
            membros.add(usuario);
        }
    }

    public void removerMembro(Usuario usuario) {
        if (!usuario.equals(lider)) {
            membros.remove(usuario);
        }
    }

    public void associarProjeto(Projeto projeto) {
        if (!projetosAssociados.contains(projeto)) {
            projetosAssociados.add(projeto);
        }
    }

    public void desassociarProjeto(Projeto projeto) {
        projetosAssociados.remove(projeto);
    }

    public int getTotalMembros() {
        return membros.size();
    }

    @Override
    public String toString() {
        return "Equipe: " + nomeEquipe +
               "\nDescrição: " + descricao +
               "\nLíder: " + (lider != null ? lider.getNomeCompleto() : "Sem líder") +
               "\nMembros: " + membros.size() +
               "\nProjetos: " + projetosAssociados.size();
    }
}
