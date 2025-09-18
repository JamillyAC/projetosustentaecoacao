package br.com.projetosustentaecoacao.domain;
import org.springframework.data.jpa.repository.JpaRepository;


	public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
	    Usuario findByLogin(String login);
	}


