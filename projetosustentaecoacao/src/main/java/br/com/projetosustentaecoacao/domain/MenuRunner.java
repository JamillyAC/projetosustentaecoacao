package br.com.projetosustentaecoacao.domain;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MenuRunner implements CommandLineRunner {

    private final GerenciadorDoSistema sistema;

    public MenuRunner(GerenciadorDoSistema sistema) {
        this.sistema = sistema;
    }

    @Override
    public void run(String... args) throws Exception {
        sistema.iniciarMenu(); // seu loop de menu interativo
    }
}

