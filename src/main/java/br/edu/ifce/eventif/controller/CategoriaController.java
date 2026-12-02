
package br.edu.ifce.eventif.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifce.eventif.model.Categoria;
import br.edu.ifce.eventif.service.CategoriaService;

@Controller
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    
    @GetMapping("/admin/categorias")
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.listarTodos());
        return "categorias";
    }

   
    @GetMapping("/admin/categorias/nova")
    public String nova(Model model) {
        model.addAttribute("categoria", new Categoria());
        model.addAttribute("modoEdicao", false);
        return "formulario-categoria";
    }

    
    @PostMapping("/admin/categorias/salvar")
    public String salvar(
            @ModelAttribute Categoria categoria,
            RedirectAttributes redirectAttributes) {

        try {
            categoriaService.atualizar(categoria);

            redirectAttributes.addFlashAttribute(
                    "mensagem", "Categoria cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "erro", e.getMessage());
        }

        return "redirect:/admin/categorias";
    }

    
    @GetMapping("/admin/categorias/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {

    	Categoria categoria = categoriaService.buscarPorId(id)
    	        .orElseThrow(() -> new IllegalArgumentException(
    	                "Categoria não encontrada."));

        model.addAttribute("categoria", categoria);
        model.addAttribute("modoEdicao", true);

        return "formulario-categoria";
    }

    
    @PostMapping("/admin/categorias/{id}/editar")
    public String atualizar(
            @PathVariable Long id,
            @ModelAttribute Categoria dados,
            RedirectAttributes redirectAttributes) {

        try {
            Categoria categoria = categoriaService.buscarPorId(id)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Categoria não encontrada."));

            categoria.setNome(dados.getNome());
            categoria.setDescricao(dados.getDescricao());

            categoriaService.atualizar(categoria);

            redirectAttributes.addFlashAttribute(
                    "mensagem", "Categoria atualizada com sucesso!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "erro", e.getMessage());
        }

        return "redirect:/admin/categorias";
    }

    
    @PostMapping("/admin/categorias/{id}/excluir")
    public String excluir(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        categoriaService.excluir(id);

        redirectAttributes.addFlashAttribute(
                "mensagem", "Categoria excluída com sucesso!");

        return "redirect:/admin/categorias";
    }
}
