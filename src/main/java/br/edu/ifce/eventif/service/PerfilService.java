package br.edu.ifce.eventif.service;

import org.springframework.stereotype.Service;
import br.edu.ifce.eventif.repository.PerfilRepository;
import br.edu.ifce.eventif.model.Perfil;
import java.util.Optional; 
import java.util.List;

@Service
public class PerfilService {

	private final PerfilRepository perfilRepository;
	
	public PerfilService(PerfilRepository perfilRepository) {
	    this.perfilRepository = perfilRepository; 
	}   
	
	public Perfil salvar(Perfil perfil) {
		if (perfilRepository.findByNome(perfil.getNome()).isPresent()) {
	        throw new IllegalArgumentException("Este perfil já está sendo utilizado.");
	    } 
		
		return perfilRepository.save(perfil);

	}
	
	public Optional<Perfil> buscarPorNome(String nome) {
	    return perfilRepository.findByNome(nome);
	}  
	
	public List<Perfil> listarTodos(){ 
		return perfilRepository.findAll();
	} 
	
	public void excluir(Long id) { 
		perfilRepository.deleteById(id);
	}
}
