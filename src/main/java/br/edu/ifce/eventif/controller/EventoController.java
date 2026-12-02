package br.edu.ifce.eventif.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import br.edu.ifce.eventif.service.AtividadeService;
import br.edu.ifce.eventif.model.Evento;
import br.edu.ifce.eventif.model.Categoria;
import br.edu.ifce.eventif.service.EventoService;
import br.edu.ifce.eventif.service.CategoriaService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; 
import br.edu.ifce.eventif.model.StatusEvento;

@Controller
public class EventoController {

    private final EventoService eventoService;
    private final CategoriaService categoriaService; 
    private final AtividadeService atividadeService;

    public EventoController(EventoService eventoService,
                            CategoriaService categoriaService, AtividadeService atividadeService) {
        this.eventoService = eventoService;
        this.categoriaService = categoriaService; 
        this.atividadeService = atividadeService;    }

    @GetMapping("/eventos")
    public String listarEventos(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(required = false) Long categoriaId,
            Model model) {

        Pageable paginacao = PageRequest.of(pagina, 10);

        Page<Evento> eventos;

        if (categoriaId != null) {
            eventos = eventoService.listarEventosPorCategoria(
                    categoriaId, paginacao);
        } else {
            eventos = eventoService.listarEventosPublicados(paginacao);
        }

        model.addAttribute("eventos", eventos);
        model.addAttribute("categorias", categoriaService.listarTodos());
        model.addAttribute("categoriaSelecionada", categoriaId);

        return "eventos";
    }

    @GetMapping("/eventos/novo")
    public String novoEvento(Model model) {

        model.addAttribute("categorias", categoriaService.listarTodos());

        return "formulario-evento";
    } 
    
    @GetMapping("/organizador/eventos/{id}/editar")
    public String editarEvento(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            Evento evento = eventoService.buscarEventoParaEdicao(id);

            model.addAttribute("evento", evento);
            model.addAttribute("categorias", categoriaService.listarTodos());

            return "editar-evento";

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/organizador/eventos";
        }
    } 
    
    @PostMapping("/organizador/eventos/editar")
    public String atualizarEvento(
            @ModelAttribute Evento evento,
            @RequestParam Long categoriaId,
            RedirectAttributes redirectAttributes) {

        try {
            Evento original = eventoService.buscarEventoParaEdicao(evento.getId());

            Categoria categoria = categoriaService.buscarPorId(categoriaId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Categoria não encontrada."));

            eventoService.atualizar(original.getId(), evento, categoria);

            redirectAttributes.addFlashAttribute(
                "mensagem", "Evento atualizado com sucesso!");

            return "redirect:/organizador/eventos";

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/organizador/eventos";
        }
    } 
    
    @PostMapping("/organizador/eventos/{id}/excluir")
    public String excluirEvento(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            eventoService.excluir(id);

            redirectAttributes.addFlashAttribute(
                "mensagem", "Evento excluído com sucesso!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                "erro", e.getMessage());
        }

        return "redirect:/organizador/eventos";
    }

    @PostMapping("/eventos/salvar")
    public String salvarEvento(
            @ModelAttribute Evento evento,
            @RequestParam("categoria.id") Long categoriaId,
            RedirectAttributes redirectAttributes,
            Model model) {

        try {
            Categoria categoria = categoriaService.buscarPorId(categoriaId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Categoria não encontrada."));

            evento.setCategoria(categoria);
            eventoService.salvar(evento);

            redirectAttributes.addFlashAttribute(
                    "mensagem", "Evento salvo com sucesso!");

            return "redirect:/eventos";

        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("evento", evento);
            model.addAttribute("categorias", categoriaService.listarTodos());

            return "formulario-evento";
        }
    }
    
    @GetMapping("/organizador/eventos")
    public String meusEventos(Model model) {
        model.addAttribute("eventos", eventoService.listarMeusEventos());
        return "meus-eventos";
    }

    @PostMapping("/organizador/eventos/{id}/publicar")
    public String publicarEvento(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            eventoService.publicar(id);
            redirectAttributes.addFlashAttribute(
                "mensagem", "Evento publicado com sucesso!"
            );
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                "erro", e.getMessage()
            );
        }

        return "redirect:/organizador/eventos";
    } 
    
    @PostMapping("/organizador/eventos/{id}/encerrar")
    public String encerrarEvento(@PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        try {
            eventoService.encerrar(id);
            redirectAttributes.addFlashAttribute("mensagem",
                    "Evento encerrado com sucesso!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/organizador/eventos";
    } 
    
    @GetMapping("/eventos/{id}")
    public String detalhesEvento(@PathVariable Long id, Model model) {

        Evento evento = eventoService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Evento não encontrado."));

        if (evento.getStatus() != StatusEvento.PUBLICADO) {
            throw new IllegalArgumentException("Este evento não está disponível.");
        }

        model.addAttribute("evento", evento); 
        
        model.addAttribute("atividades", atividadeService.listarPorEvento(id));

        return "detalhes-evento";
    } 
}

