package br.edu.ifce.eventif.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import br.edu.ifce.eventif.model.Perfil;
import br.edu.ifce.eventif.repository.PerfilRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner inicializarPerfis(PerfilRepository perfilRepository) {
        return args -> {
            criarPerfil(perfilRepository, "ADMIN");
            criarPerfil(perfilRepository, "ORGANIZADOR");
            criarPerfil(perfilRepository, "PARTICIPANTE");
        };
    }

    private void criarPerfil(PerfilRepository repository, String nome) {
        if (repository.findByNome(nome).isEmpty()) {
            Perfil perfil = new Perfil();
            perfil.setNome(nome);
            perfil.setDescricao("Perfil " + nome);
            repository.save(perfil);
        }
    }
}
