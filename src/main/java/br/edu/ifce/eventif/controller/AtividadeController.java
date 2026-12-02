
package br.edu.ifce.eventif.controller;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifce.eventif.model.Atividade;
import br.edu.ifce.eventif.model.Evento;
import br.edu.ifce.eventif.repository.EventoRepository;
import br.edu.ifce.eventif.repository.AtividadeRepository;
import br.edu.ifce.eventif.service.AtividadeService;

@Controller
public class AtividadeController {

    private final AtividadeService atividadeService;
    private final EventoRepository eventoRepository;
    private final AtividadeRepository atividadeRepository;

    public AtividadeController(
            AtividadeService atividadeService,
            EventoRepository eventoRepository,
            AtividadeRepository atividadeRepository) {

        this.atividadeService = atividadeService;
        this.eventoRepository = eventoRepository;
        this.atividadeRepository = atividadeRepository;
    }

    
    private void verificarResponsavel(Evento evento, Authentication autenticacao) {

        if (!evento.getOrganizador().getEmail().equals(autenticacao.getName())) {
            throw new AccessDeniedException("Você não tem permissão para gerenciar este evento.");
        }
    }

    
    @GetMapping("/organizador/eventos/{id}/atividades")
    public String listar(
            @PathVariable Long id,
            Model model,
            Authentication autenticacao) {

        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado."));

        verificarResponsavel(evento, autenticacao);

        model.addAttribute("atividades", atividadeService.listarPorEvento(id));
        model.addAttribute("eventoId", id);

        return "atividades";
    }

    
    @GetMapping("/organizador/eventos/{id}/atividades/nova")
    public String nova(
            @PathVariable Long id,
            Model model,
            Authentication autenticacao) {

        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado."));

        verificarResponsavel(evento, autenticacao);

        Atividade atividade = new Atividade();
        atividade.setEvento(evento);

        model.addAttribute("atividade", atividade);
        model.addAttribute("eventoId", id);
        model.addAttribute("modoEdicao", false);

        return "formulario-atividade";
    }

    
    @PostMapping("/organizador/eventos/{id}/atividades/salvar")
    public String salvar(
            @PathVariable Long id,
            @ModelAttribute Atividade atividade,
            Authentication autenticacao,
            RedirectAttributes redirectAttributes) {

        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado."));

        verificarResponsavel(evento, autenticacao);

        atividade.setId(null);
        atividade.setEvento(evento);

        atividadeService.salvar(atividade);

        redirectAttributes.addFlashAttribute(
                "mensagem", "Atividade cadastrada com sucesso!");

        return "redirect:/organizador/eventos/" + id + "/atividades";
    }

   
    @GetMapping("/organizador/eventos/{eventoId}/atividades/{atividadeId}/editar")
    public String editar(
            @PathVariable Long eventoId,
            @PathVariable Long atividadeId,
            Model model,
            Authentication autenticacao) {

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado."));

        verificarResponsavel(evento, autenticacao);

        Atividade atividade = atividadeRepository.findById(atividadeId)
                .orElseThrow(() -> new IllegalArgumentException("Atividade não encontrada."));

        if (!atividade.getEvento().getId().equals(eventoId)) {
            throw new IllegalArgumentException("Atividade não pertence a este evento.");
        }

        model.addAttribute("atividade", atividade);
        model.addAttribute("eventoId", eventoId);
        model.addAttribute("modoEdicao", true);

        return "formulario-atividade";
    }

    
    @PostMapping("/organizador/eventos/{eventoId}/atividades/{atividadeId}/editar")
    public String atualizar(
            @PathVariable Long eventoId,
            @PathVariable Long atividadeId,
            @ModelAttribute Atividade dados,
            Authentication autenticacao,
            RedirectAttributes redirectAttributes) {

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado."));

        verificarResponsavel(evento, autenticacao);

        Atividade atividade = atividadeRepository.findById(atividadeId)
                .orElseThrow(() -> new IllegalArgumentException("Atividade não encontrada."));

        if (!atividade.getEvento().getId().equals(eventoId)) {
            throw new IllegalArgumentException("Atividade não pertence a este evento.");
        }

        atividade.setTitulo(dados.getTitulo());
        atividade.setDescricao(dados.getDescricao());
        atividade.setDataInicio(dados.getDataInicio());
        atividade.setDataFim(dados.getDataFim());
        atividade.setTipo(dados.getTipo());

        atividadeService.salvar(atividade);

        redirectAttributes.addFlashAttribute(
                "mensagem", "Atividade atualizada com sucesso!");

        return "redirect:/organizador/eventos/" + eventoId + "/atividades";
    }

    
    @PostMapping("/organizador/eventos/{eventoId}/atividades/{atividadeId}/excluir")
    public String excluir(
            @PathVariable Long eventoId,
            @PathVariable Long atividadeId,
            Authentication autenticacao,
            RedirectAttributes redirectAttributes) {

        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado."));

        verificarResponsavel(evento, autenticacao);

        Atividade atividade = atividadeRepository.findById(atividadeId)
                .orElseThrow(() -> new IllegalArgumentException("Atividade não encontrada."));

        if (!atividade.getEvento().getId().equals(eventoId)) {
            throw new IllegalArgumentException("Atividade não pertence a este evento.");
        }

        atividadeService.excluir(atividadeId);

        redirectAttributes.addFlashAttribute(
                "mensagem", "Atividade excluída com sucesso!");

        return "redirect:/organizador/eventos/" + eventoId + "/atividades";
    }
}
