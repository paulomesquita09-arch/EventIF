package br.edu.ifce.eventif.repository;

import org.springframework.data.jpa.repository.JpaRepository;  
import br.edu.ifce.eventif.model.Categoria;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
	
	Optional<Categoria> findByNome(String nome);
}
