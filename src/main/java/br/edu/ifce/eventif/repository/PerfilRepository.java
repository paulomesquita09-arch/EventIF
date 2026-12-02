package br.edu.ifce.eventif.repository; 

import org.springframework.data.jpa.repository.JpaRepository;
import br.edu.ifce.eventif.model.Perfil;
import java.util.Optional;

public interface PerfilRepository extends JpaRepository<Perfil, Long>{
	
	Optional<Perfil> findByNome(String nome);
}
