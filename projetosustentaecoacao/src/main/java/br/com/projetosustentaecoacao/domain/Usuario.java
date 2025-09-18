package br.com.projetosustentaecoacao.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Usuario extends Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cargo;

    @Column(nullable = false, unique = true)
    private String login;

    private String senha;

    @Enumerated(EnumType.STRING)
    private TipoPerfil perfil;

    @ManyToMany
    @JoinTable(
        name = "usuario_projeto",
        joinColumns = @JoinColumn(name = "usuario_id"),
        inverseJoinColumns = @JoinColumn(name = "projeto_id")
    )
    private List<Projeto> projetosParticipando = new ArrayList<>();

    // Construtor padrão
    public Usuario() {
    }

    // Construtor parametrizado
    public Usuario(String nomeCompleto, String cpf, String email, String cargo,
                   String login, String senha, TipoPerfil perfil) {
        super(nomeCompleto, cpf, email);
        this.cargo = cargo;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public TipoPerfil getPerfil() { return perfil; }
    public void setPerfil(TipoPerfil perfil) { this.perfil = perfil; }
    public List<Projeto> getProjetosParticipando() { return projetosParticipando; }

    // Métodos de negócio
    public void adicionarProjeto(Projeto projeto) {
        if (!projetosParticipando.contains(projeto)) {
            projetosParticipando.add(projeto);
        }
    }

    public boolean podeGerenciarProjetos() {
        return perfil == TipoPerfil.GERENTE || perfil == TipoPerfil.ADMINISTRADOR;
    }

    public void listarMeusProjetos() {
        System.out.println("\n📋 MEUS PROJETOS:");
        if (projetosParticipando.isEmpty()) {
            System.out.println("Você não está participando de nenhum projeto.");
        } else {
            for (int i = 0; i < projetosParticipando.size(); i++) {
                Projeto projeto = projetosParticipando.get(i);
                System.out.println((i + 1) + ". " + projeto.getNomeProjeto() +
                                   " - " + projeto.getStatus());
            }
        }
    }

    @Override
    public String toString() {
        return "Usuario: " + getNomeCompleto() +
                " | Cargo: " + cargo +
                " | Login: " + login +
                " | Perfil: " + perfil +
                " | Projetos: " + projetosParticipando.size();
    }
}
