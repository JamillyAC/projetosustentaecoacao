package br.com.projetosustentaecoacao.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Component;

@Component
public class GerenciadorDoSistema {

    private final UsuarioRepository usuarioRepository;
    private final ProjetoRepository projetoRepository;
    private final EquipeRepository equipeRepository;
    private Scanner scanner;
    private Usuario usuarioLogado;

    // Construtor com injeção dos Repositories
    public GerenciadorDoSistema(UsuarioRepository usuarioRepository,
                                ProjetoRepository projetoRepository,
                                EquipeRepository equipeRepository) {
        this.usuarioRepository = usuarioRepository;
        this.projetoRepository = projetoRepository;
        this.equipeRepository = equipeRepository;
        this.scanner = new Scanner(System.in);
        this.usuarioLogado = null;
    }

    // ==================== MENU ====================
    public void iniciarMenu() {
        int opcao = 0;

        System.out.println("🏢 BEM-VINDO AO SISTEMA DE GERENCIAMENTO DE PROJETOS!");
        System.out.println("Sistema com classes: Usuario, Projeto, Equipe e Pessoa");

        while (opcao != 9) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Fazer Login");
            System.out.println("3. Cadastrar Projeto");
            System.out.println("4. Cadastrar Equipe");
            System.out.println("5. Listar Usuários");
            System.out.println("6. Listar Projetos");
            System.out.println("7. Listar Equipes");
            System.out.println("8. Logout");
            System.out.println("9. Sair");

            if (usuarioLogado != null) {
                System.out.println("\n👤 Logado como: " + usuarioLogado.getNomeCompleto());
            }

            System.out.print("Escolha uma opção: ");
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // limpa buffer

                switch (opcao) {
                    case 1: cadastrarUsuario(); break;
                    case 2: fazerLogin(); break;
                    case 3: cadastrarProjeto(); break;
                    case 4: cadastrarEquipe(); break;
                    case 5: listarUsuarios(); break;
                    case 6: listarProjetos(); break;
                    case 7: listarEquipes(); break;
                    case 8: logout(); break;
                    case 9: System.out.println("🏢 Obrigado por usar o sistema!"); break;
                    default: System.out.println("❌ Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("❌ Erro: Digite apenas números!");
                scanner.nextLine();
                opcao = 0;
            }
        }
    }

    // ==================== MÉTODOS ====================

    public void cadastrarUsuario() {
        System.out.println("\n=== CADASTRO DE USUÁRIO ===");
        try {
            System.out.print("Nome completo: ");
            String nome = scanner.nextLine();

            System.out.print("CPF: ");
            String cpf = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.print("Cargo: ");
            String cargo = scanner.nextLine();

            System.out.print("Login: ");
            String login = scanner.nextLine();

            // Verifica login existente
            if (usuarioRepository.findByLogin(login) != null) {
                System.out.println("❌ Login já existe! Tente outro.");
                return;
            }

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            TipoPerfil perfil = escolherPerfil();
            if (perfil == null) {
                System.out.println("❌ Perfil inválido, usuário não cadastrado.");
                return;
            }

            Usuario novoUsuario = new Usuario(nome, cpf, email, cargo, login, senha, perfil);
            usuarioRepository.save(novoUsuario);

            System.out.println("✅ Usuário cadastrado com sucesso!");
            System.out.println(novoUsuario);

        } catch (Exception e) {
            System.out.println("❌ Erro no cadastro: " + e.getMessage());
            scanner.nextLine();
        }
    }

    public TipoPerfil escolherPerfil() {
        System.out.println("\nEscolha o perfil:");
        System.out.println("1. Administrador");
        System.out.println("2. Gerente");
        System.out.println("3. Colaborador");
        System.out.print("Opção: ");

        int opcaoPerfil = scanner.nextInt();
        scanner.nextLine();

        switch (opcaoPerfil) {
            case 1: return TipoPerfil.ADMINISTRADOR;
            case 2: return TipoPerfil.GERENTE;
            case 3: return TipoPerfil.COLABORADOR;
            default: return null;
        }
    }

    public void fazerLogin() {
        System.out.println("\n=== LOGIN ===");
        try {
            System.out.print("Login: ");
            String login = scanner.nextLine();

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            Usuario user = usuarioRepository.findByLogin(login);
            if (user != null && user.getSenha().equals(senha)) {
                usuarioLogado = user;
                System.out.println("✅ Login realizado com sucesso!");
                System.out.println("Bem-vindo, " + user.getNomeCompleto());
            } else {
                System.out.println("❌ Login ou senha incorretos!");
            }

        } catch (Exception e) {
            System.out.println("❌ Erro no login: " + e.getMessage());
        }
    }

    public void cadastrarProjeto() {
        if (usuarioLogado == null || !usuarioLogado.podeGerenciarProjetos()) {
            System.out.println("❌ Apenas gerentes e administradores podem criar projetos!");
            return;
        }

        System.out.println("\n=== CADASTRO DE PROJETO ===");
        try {
            System.out.print("Nome do projeto: ");
            String nome = scanner.nextLine();

            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();

            System.out.print("Data de início (AAAA-MM-DD): ");
            LocalDate dataInicio = LocalDate.parse(scanner.nextLine());

            System.out.print("Data de término prevista (AAAA-MM-DD): ");
            LocalDate dataTermino = LocalDate.parse(scanner.nextLine());

            Projeto novoProjeto = new Projeto(nome, descricao, dataInicio, dataTermino, usuarioLogado);
            projetoRepository.save(novoProjeto);

            System.out.println("✅ Projeto cadastrado com sucesso!");
            System.out.println(novoProjeto);

        } catch (Exception e) {
            System.out.println("❌ Erro no cadastro: " + e.getMessage());
        }
    }

    public void cadastrarEquipe() {
        if (usuarioLogado == null) {
            System.out.println("❌ Faça login primeiro!");
            return;
        }

        System.out.println("\n=== CADASTRO DE EQUIPE ===");
        try {
            System.out.print("Nome da equipe: ");
            String nome = scanner.nextLine();

            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();

            Equipe novaEquipe = new Equipe(nome, descricao, usuarioLogado);
            equipeRepository.save(novaEquipe);

            System.out.println("✅ Equipe cadastrada com sucesso!");
            System.out.println(novaEquipe);

        } catch (Exception e) {
            System.out.println("❌ Erro no cadastro: " + e.getMessage());
        }
    }

    public void listarUsuarios() {
        System.out.println("\n👥 USUÁRIOS CADASTRADOS:");
        System.out.println("─".repeat(60));
        List<Usuario> usuarios = usuarioRepository.findAll();
        if (usuarios.isEmpty()) System.out.println("Nenhum usuário cadastrado.");
        else usuarios.forEach(u -> System.out.println(u + "\n"));
    }

    public void listarProjetos() {
        System.out.println("\n📋 PROJETOS CADASTRADOS:");
        System.out.println("─".repeat(60));
        List<Projeto> projetos = projetoRepository.findAll();
        if (projetos.isEmpty()) System.out.println("Nenhum projeto cadastrado.");
        else projetos.forEach(p -> System.out.println(p + "\n"));
    }

    public void listarEquipes() {
        System.out.println("\n👥 EQUIPES CADASTRADAS:");
        System.out.println("─".repeat(60));
        List<Equipe> equipes = equipeRepository.findAll();
        if (equipes.isEmpty()) System.out.println("Nenhuma equipe cadastrada.");
        else equipes.forEach(e -> System.out.println(e + "\n"));
    }

    public void logout() {
        if (usuarioLogado != null) {
            System.out.println("✅ Logout realizado. Até logo, " + usuarioLogado.getNomeCompleto());
            usuarioLogado = null;
        }
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }
}
