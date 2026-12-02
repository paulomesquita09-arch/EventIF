package br.edu.ifce.eventif;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import br.edu.ifce.eventif.model.Perfil;
import br.edu.ifce.eventif.repository.PerfilRepository;

@SpringBootApplication
public class EventifApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventifApplication.class, args);
    }

    @Bean
    CommandLineRunner cadastrarPerfis(PerfilRepository perfilRepository) {
        return args -> {

            if (perfilRepository.findByNome("ADMIN").isEmpty()) {
                Perfil perfil = new Perfil();
                perfil.setNome("ADMIN");
                perfil.setDescricao("Administrador do sistema");
                perfilRepository.save(perfil);
            }

            if (perfilRepository.findByNome("ORGANIZADOR").isEmpty()) {
                Perfil perfil = new Perfil();
                perfil.setNome("ORGANIZADOR");
                perfil.setDescricao("Organizador de eventos");
                perfilRepository.save(perfil);
            }

            if (perfilRepository.findByNome("PARTICIPANTE").isEmpty()) {
                Perfil perfil = new Perfil();
                perfil.setNome("PARTICIPANTE");
                perfil.setDescricao("Participante de eventos");
                perfilRepository.save(perfil);
            }
        };
    }
}
