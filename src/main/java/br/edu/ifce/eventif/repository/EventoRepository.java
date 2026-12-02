package br.edu.ifce.eventif.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.edu.ifce.eventif.model.StatusEvento;
import br.edu.ifce.eventif.model.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    Optional<Evento> findByTitulo(String titulo);

    List<Evento> findByStatus(StatusEvento status);

    Page<Evento> findByStatus(StatusEvento status, Pageable pageable);

    List<Evento> findByOrganizadorId(Long organizadorId);

    Page<Evento> findByStatusAndCategoriaId(
            StatusEvento status,
            Long categoriaId,
            Pageable pageable
    );
}