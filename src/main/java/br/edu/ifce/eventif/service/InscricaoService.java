
package br.edu.ifce.eventif.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import br.edu.ifce.eventif.model.Evento;
import br.edu.ifce.eventif.model.Inscricao;
import br.edu.ifce.eventif.model.StatusEvento;
import br.edu.ifce.eventif.model.Usuario;
import java.util.List;
import br.edu.ifce.eventif.repository.EventoRepository;
import br.edu.ifce.eventif.repository.InscricaoRepository;
import br.edu.ifce.eventif.repository.UsuarioRepository;

@Service
public class InscricaoService {

    private final InscricaoRepository inscricaoRepository;
    private final EventoRepository eventoRepository;
    private final UsuarioRepository usuarioRepository;

    public InscricaoService(
            InscricaoRepository inscricaoRepository,
            EventoRepository eventoRepository,
            UsuarioRepository usuarioRepository) {

        this.inscricaoRepository = inscricaoRepository;
        this.eventoRepository = eventoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Inscricao inscrever(Long eventoId) {

        Authentication autenticacao =
            SecurityContextHolder.getContext().getAuthentication();

        String email = autenticacao.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("Usuário não encontrado."));

        Evento evento = eventoRepository.findById(eventoId)
            .orElseThrow(() ->
                new IllegalArgumentException("Evento não encontrado."));

        if (evento.getStatus() != StatusEvento.PUBLICADO) {
            throw new IllegalArgumentException(
                "Não é possível se inscrever neste evento."
            );
        }

        if (inscricaoRepository.existsByUsuarioIdAndEventoId(
                usuario.getId(), eventoId)) {
            throw new IllegalArgumentException(
                "Você já está inscrito neste evento."
            );
        }

        Integer quantidade =
            inscricaoRepository.countByEventoId(eventoId);

        if (quantidade >= evento.getCapacidade()) {
            throw new IllegalArgumentException(
                "As vagas deste evento estão esgotadas."
            );
        }

        Inscricao inscricao = new Inscricao();
        inscricao.setUsuario(usuario);
        inscricao.setEvento(evento);
        inscricao.setDataInscricao(LocalDateTime.now());
        inscricao.setPresente(false);

        return inscricaoRepository.save(inscricao);
    } 
    
    public List<Inscricao> listarMinhasInscricoes() {

        Authentication autenticacao =
            SecurityContextHolder.getContext().getAuthentication();

        String email = autenticacao.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("Usuário não encontrado."));

        return inscricaoRepository.findByUsuarioId(usuario.getId());
    } 
    
    public void cancelarInscricao(Long eventoId) {

        Authentication autenticacao =
            SecurityContextHolder.getContext().getAuthentication();

        String email = autenticacao.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("Usuário não encontrado."));

        Inscricao inscricao =
            inscricaoRepository.findByUsuarioIdAndEventoId(
                usuario.getId(), eventoId
            ).orElseThrow(() ->
                new IllegalArgumentException("Inscrição não encontrada."));

        if (!inscricao.getEvento().getDataInicio().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                "Não é possível cancelar a inscrição após o início do evento."
            );
        }

        inscricaoRepository.delete(inscricao);
    } 
    
    public List<Inscricao> listarInscricoesDoEvento(Long eventoId) {
        return inscricaoRepository.findByEventoId(eventoId);
    } 
    
    public void marcarPresenca(Long inscricaoId) {

        Authentication autenticacao =
                SecurityContextHolder.getContext().getAuthentication();

        String email = autenticacao.getName();

        Inscricao inscricao = inscricaoRepository.findById(inscricaoId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Inscrição não encontrada."));

        String emailOrganizador =
                inscricao.getEvento().getOrganizador().getEmail();

        if (!emailOrganizador.equals(email)) {
            throw new IllegalArgumentException(
                    "Você não tem permissão para registrar presença neste evento.");
        }

        inscricao.setPresente(true);
        inscricaoRepository.save(inscricao);
    }
    
    public Long buscarEventoDaInscricao(Long inscricaoId) {
        Inscricao inscricao = inscricaoRepository.findById(inscricaoId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Inscrição não encontrada."));

        return inscricao.getEvento().getId();
    } 
    
    public Inscricao obterInscricaoParaCertificado(Long eventoId) {
        Authentication autenticacao =
                SecurityContextHolder.getContext().getAuthentication();

        String email = autenticacao.getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() ->
                    new IllegalArgumentException("Usuário não encontrado."));

        Inscricao inscricao = inscricaoRepository
                .findByUsuarioIdAndEventoId(usuario.getId(), eventoId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Inscrição não encontrada."));

        if (inscricao.getEvento().getStatus() != StatusEvento.ENCERRADO) {
            throw new IllegalArgumentException(
                    "O certificado estará disponível após o encerramento do evento.");
        }

        if (!inscricao.isPresente()) {
            throw new IllegalArgumentException(
                    "Você precisa ter presença registrada para emitir o certificado.");
        }

        return inscricao;
    }
}

