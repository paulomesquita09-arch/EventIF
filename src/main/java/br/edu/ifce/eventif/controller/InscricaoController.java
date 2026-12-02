
package br.edu.ifce.eventif.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import br.edu.ifce.eventif.service.InscricaoService; 
import br.edu.ifce.eventif.model.Inscricao; 
import br.edu.ifce.eventif.service.EventoService; 

@Controller
public class InscricaoController {

    private final InscricaoService inscricaoService; 
    private final EventoService eventoService;

    public InscricaoController(InscricaoService inscricaoService, EventoService eventoService) {
        this.inscricaoService = inscricaoService; 
        this.eventoService = eventoService;
    }

    @PostMapping("/participante/eventos/{id}/inscrever")
    public String inscrever(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            inscricaoService.inscrever(id);

            redirectAttributes.addFlashAttribute(
                "mensagem", "Inscrição realizada com sucesso!"
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                "erro", e.getMessage()
            );
        }

        return "redirect:/eventos";
    } 
    
    @GetMapping("/participante/minhas-inscricoes")
    public String minhasInscricoes(Model model) {

        model.addAttribute(
            "inscricoes",
            inscricaoService.listarMinhasInscricoes()
        );

        return "minhas-inscricoes";
    } 
    
    @PostMapping("/participante/eventos/{id}/cancelar")
    public String cancelarInscricao(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            inscricaoService.cancelarInscricao(id);
            redirectAttributes.addFlashAttribute("mensagem",
                    "Inscrição cancelada com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/participante/minhas-inscricoes";
    } 
    
    @GetMapping("/organizador/eventos/{id}/inscricoes")
    public String listarInscricoesDoEvento(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            eventoService.verificarResponsavel(id);

            model.addAttribute(
                "inscricoes",
                inscricaoService.listarInscricoesDoEvento(id)
            );

            model.addAttribute("eventoId", id);

            return "inscricoes-evento";

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/organizador/eventos";
        }
    } 
    
    @PostMapping("/organizador/inscricoes/{id}/presenca")
    public String marcarPresenca(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            inscricaoService.marcarPresenca(id);
            redirectAttributes.addFlashAttribute("mensagem",
                    "Presença registrada com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/organizador/eventos/" +
        inscricaoService.buscarEventoDaInscricao(id) +
        "/inscricoes";
    } 
    
    @GetMapping("/participante/eventos/{id}/certificado")
    public String emitirCertificado(@PathVariable Long id, Model model,
            RedirectAttributes redirectAttributes) {
        try {
            Inscricao inscricao =
                    inscricaoService.obterInscricaoParaCertificado(id);

            model.addAttribute("inscricao", inscricao);

            return "certificado";

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());

            return "redirect:/participante/minhas-inscricoes";
        }
    }
}
