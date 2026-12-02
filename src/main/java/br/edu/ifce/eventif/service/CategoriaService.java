package br.edu.ifce.eventif.service;

import org.springframework.stereotype.Service;  
import br.edu.ifce.eventif.repository.CategoriaRepository;
import br.edu.ifce.eventif.model.Categoria;
import java.util.Optional; 
import java.util.List;

@Service
public class CategoriaService {

	private final CategoriaRepository categoriaRepository; 
	
	public CategoriaService(CategoriaRepository categoriaRepository) {
	    this.categoriaRepository = categoriaRepository;
	    
	}  
	
	public Categoria salvar(Categoria categoria) {
	    if (categoriaRepository.findByNome(categoria.getNome()).isPresent()) {
	        throw new IllegalArgumentException("Esta categoria já está cadastrada.");
	    }

	    return categoriaRepository.save(categoria);
	}

	public Categoria atualizar(Categoria categoria) {
	    Optional<Categoria> existente =
	            categoriaRepository.findByNome(categoria.getNome());

	    if (existente.isPresent()
	            && !existente.get().getId().equals(categoria.getId())) {
	        throw new IllegalArgumentException("Esta categoria já está cadastrada.");
	    }

	    return categoriaRepository.save(categoria);
	}
	
	public Optional<Categoria> buscarPorNome(String nome) {
	    return categoriaRepository.findByNome(nome);
	}  
	
	public List<Categoria> listarTodos(){ 
		return categoriaRepository.findAll();
	} 
	
	public void excluir(Long id) { 
		categoriaRepository.deleteById(id);
	} 
	
	public Optional<Categoria> buscarPorId(Long id) {
	    return categoriaRepository.findById(id);
	}
}
