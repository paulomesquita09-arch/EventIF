package br.edu.ifce.eventif.repository;

import org.springframework.data.jpa.repository.JpaRepository; 
import br.edu.ifce.eventif.model.Inscricao; 
import java.util.Optional; 
import java.time.LocalDateTime;
import java.util.List;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long>{
	
	Optional<Inscricao> findByDataInscricao(LocalDateTime dataInscricao); 
	
	boolean existsByUsuarioIdAndEventoId(Long usuarioId, Long eventoId); 
	
	Integer countByEventoId(Long eventoId); 
	
	List<Inscricao> findByUsuarioId(Long usuarioId); 
	
	Optional<Inscricao> findByUsuarioIdAndEventoId(Long usuarioId, Long eventoId); 
	
	List<Inscricao> findByEventoId(Long eventoId);
}
