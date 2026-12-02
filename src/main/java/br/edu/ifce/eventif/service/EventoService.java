package br.edu.ifce.eventif.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;  
import br.edu.ifce.eventif.repository.EventoRepository;
import br.edu.ifce.eventif.model.Evento;
import java.util.Optional;  
import java.util.List;  
import java.time.LocalDateTime; 
import br.edu.ifce.eventif.model.StatusEvento; 
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import br.edu.ifce.eventif.repository.UsuarioRepository;
import br.edu.ifce.eventif.model.Usuario; 
import br.edu.ifce.eventif.model.Categoria; 
import br.edu.ifce.eventif.repository.AtividadeRepository;
import br.edu.ifce.eventif.repository.InscricaoRepository;

@Service
public class EventoService {

	private final EventoRepository eventoRepository;
	private final UsuarioRepository usuarioRepository; 
	private final AtividadeRepository atividadeRepository;
	private final InscricaoRepository inscricaoRepository;
	
	public EventoService(
	        EventoRepository eventoRepository,
	        UsuarioRepository usuarioRepository,
	        AtividadeRepository atividadeRepository,
	        InscricaoRepository inscricaoRepository) {

	    this.eventoRepository = eventoRepository;
	    this.usuarioRepository = usuarioRepository;
	    this.atividadeRepository = atividadeRepository;
	    this.inscricaoRepository = inscricaoRepository;
	}  
	
	public Evento publicar(Long id) {

	    Evento evento = eventoRepository.findById(id)
	        .orElseThrow(() -> new IllegalArgumentException(
	            "Evento não encontrado."
	        ));

	    Authentication autenticacao =
	        SecurityContextHolder.getContext().getAuthentication();

	    String email = autenticacao.getName();

	    Usuario organizador = usuarioRepository.findByEmail(email)
	        .orElseThrow(() -> new IllegalArgumentException(
	            "Organizador não encontrado."
	        ));

	    if (!evento.getOrganizador().getId().equals(organizador.getId())) {
	        throw new IllegalArgumentException(
	            "Você não pode publicar um evento de outro organizador."
	        );
	    }

	    evento.setStatus(StatusEvento.PUBLICADO);

	    return eventoRepository.save(evento);
	}
	
	public Evento salvar(Evento evento) {

	    LocalDateTime agora = LocalDateTime.now();

	    if (!evento.getDataInicio().isAfter(agora)) {
	        throw new IllegalArgumentException(
	            "A data de início do evento deve ser futura."
	        );
	    }

	    if (!evento.getDataFim().isAfter(evento.getDataInicio())) {
	        throw new IllegalArgumentException(
	            "A data de fim deve ser posterior à data de início."
	        );
	    }

	    
	    Authentication autenticacao =
	        SecurityContextHolder.getContext().getAuthentication();

	    String email = autenticacao.getName();

	    Usuario organizador = usuarioRepository.findByEmail(email)
	        .orElseThrow(() -> new IllegalArgumentException(
	            "Usuário organizador não encontrado."
	        ));

	    
	    evento.setOrganizador(organizador);

	    
	    if (evento.getStatus() == null) {
	        evento.setStatus(StatusEvento.RASCUNHO);
	    }

	    return eventoRepository.save(evento);
	}
	
	public Optional<Evento> buscarPorTitulo(String titulo) {
	    return eventoRepository.findByTitulo(titulo);
	}  
	
	public List<Evento> listarTodos(){ 
		return eventoRepository.findAll();
	} 
	
	public void excluir(Long id) {

	    Evento evento = buscarEventoParaEdicao(id);

	    if (!atividadeRepository.findByEventoId(id).isEmpty()) {
	        throw new IllegalArgumentException(
	            "Não é possível excluir um evento que possui atividades cadastradas.");
	    }

	    if (inscricaoRepository.countByEventoId(id) > 0) {
	        throw new IllegalArgumentException(
	            "Não é possível excluir um evento que possui inscrições.");
	    }

	    eventoRepository.delete(evento);
	}
	
	public void encerrar(Long id) {
	    Evento evento = eventoRepository.findById(id)
	            .orElseThrow(() ->
	                new IllegalArgumentException("Evento não encontrado."));

	    Authentication autenticacao =
	            SecurityContextHolder.getContext().getAuthentication();

	    String email = autenticacao.getName();

	    if (!evento.getOrganizador().getEmail().equals(email)) {
	        throw new IllegalArgumentException(
	                "Você não pode encerrar este evento.");
	    }

	    evento.setStatus(StatusEvento.ENCERRADO);
	    eventoRepository.save(evento);
	}
	
	public List<Evento> listarEventosPublicados() {
	    return eventoRepository.findByStatus(StatusEvento.PUBLICADO);
	}
	
	public Page<Evento> listarEventosPublicados(Pageable pageable) {
	    Page<Evento> pagina = eventoRepository.findByStatus(
	        StatusEvento.PUBLICADO, pageable
	    );

	    return pagina;
	}  
	
	public Page<Evento> listarEventosPorCategoria(
	        Long categoriaId, Pageable pageable) {

	    return eventoRepository.findByStatusAndCategoriaId(
	        StatusEvento.PUBLICADO,
	        categoriaId,
	        pageable
	    );
	}
	
	public List<Evento> listarMeusEventos() {
	    Authentication autenticacao =
	        SecurityContextHolder.getContext().getAuthentication();

	    String email = autenticacao.getName();

	    Usuario organizador = usuarioRepository.findByEmail(email)
	        .orElseThrow(() ->
	            new IllegalArgumentException("Organizador não encontrado."));

	    return eventoRepository.findByOrganizadorId(organizador.getId());
	}  
	
	public Optional<Evento> buscarPorId(Long id) {
	    return eventoRepository.findById(id);
	} 
	
	public void verificarResponsavel(Long eventoId) {
	    Authentication autenticacao =
	            SecurityContextHolder.getContext().getAuthentication();

	    String email = autenticacao.getName();

	    Evento evento = eventoRepository.findById(eventoId)
	            .orElseThrow(() ->
	                new IllegalArgumentException("Evento não encontrado.")
	            );

	    String emailOrganizador = evento.getOrganizador().getEmail();

	    if (!emailOrganizador.equals(email)) {
	        throw new IllegalArgumentException(
	            "Você não tem permissão para acessar os participantes deste evento."
	        );
	    }
	} 
	
	public Evento buscarEventoParaEdicao(Long id) {
	    verificarResponsavel(id);

	    return eventoRepository.findById(id)
	            .orElseThrow(() ->
	                new IllegalArgumentException("Evento não encontrado."));
	} 
	
	public Evento atualizar(Long id, Evento dadosAtualizados, Categoria categoria) {

	    Evento existente = buscarEventoParaEdicao(id);

	    if (!dadosAtualizados.getDataInicio().isAfter(LocalDateTime.now())) {
	        throw new IllegalArgumentException(
	            "A data de início do evento deve ser futura.");
	    }

	    if (!dadosAtualizados.getDataFim().isAfter(dadosAtualizados.getDataInicio())) {
	        throw new IllegalArgumentException(
	            "A data de fim deve ser posterior à data de início.");
	    }

	    existente.setTitulo(dadosAtualizados.getTitulo());
	    existente.setDescricao(dadosAtualizados.getDescricao());
	    existente.setLocal(dadosAtualizados.getLocal());
	    existente.setDataInicio(dadosAtualizados.getDataInicio());
	    existente.setDataFim(dadosAtualizados.getDataFim());
	    existente.setCapacidade(dadosAtualizados.getCapacidade());
	    existente.setCategoria(categoria);

	    return eventoRepository.save(existente);
	}
	
}