package br.com.projetosustentaecoacao.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.FormLoginConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
public class Configuracao {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Desabilita CSRF para o H2 Console
            .csrf(csrf -> csrf.disable())
            // Permite acesso ao H2 Console
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/h2-console/**").permitAll()
                .anyRequest().authenticated()
            )
            // Para permitir o H2 Console funcionar dentro de frames
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
            // Form login padrão
            .formLogin(withDefaults());

        return http.build();
    }
}




