package br.edu.ifce.eventif.repository;

import org.springframework.data.jpa.repository.JpaRepository; 
import br.edu.ifce.eventif.model.Atividade;
import java.util.Optional;  
import java.util.List;

public interface AtividadeRepository extends JpaRepository<Atividade, Long>{

	Optional<Atividade> findByTitulo(String titulo); 
	
	List<Atividade> findByEventoId(Long eventoId);
}
