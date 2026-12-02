package br.edu.ifce.eventif.service;

import org.springframework.stereotype.Service;  
import br.edu.ifce.eventif.repository.UsuarioRepository; 
import br.edu.ifce.eventif.model.Usuario; 
import java.util.List; 
import org.springframework.security.crypto.password.PasswordEncoder; 
import br.edu.ifce.eventif.model.Perfil;
import br.edu.ifce.eventif.repository.PerfilRepository;
import java.util.ArrayList; 
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;  
	private final PasswordEncoder passwordEncoder; 
	private final PerfilRepository perfilRepository;
	
	public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, PerfilRepository perfilRepository) {
	    this.usuarioRepository = usuarioRepository;  
	    this.passwordEncoder = passwordEncoder; 
	    this.perfilRepository = perfilRepository;
	} 
	

public Usuario salvar(Usuario usuario) {

    if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
        throw new IllegalArgumentException(
            "Este e-mail já está sendo utilizado.");
    }

    Perfil participante = perfilRepository.findByNome("PARTICIPANTE")
        .orElseThrow(() -> new IllegalArgumentException(
            "Perfil PARTICIPANTE não cadastrado."));

    usuario.setPerfis(new ArrayList<>(List.of(participante)));

    usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

    return usuarioRepository.save(usuario);
}
 
	
	public List<Usuario> listarTodos(){ 
		return usuarioRepository.findAll();
	} 
	
	public void excluir(Long id) { 
		usuarioRepository.deleteById(id);
	} 
	
	@Transactional
	public void tornarOrganizador(Long usuarioId) {

	    Usuario usuario = usuarioRepository.findById(usuarioId)
	        .orElseThrow(() ->
	            new IllegalArgumentException("Usuário não encontrado."));

	    Perfil organizador = perfilRepository.findByNome("ORGANIZADOR")
	        .orElseThrow(() ->
	            new IllegalArgumentException("Perfil ORGANIZADOR não cadastrado."));

	    boolean jaEhOrganizador = usuario.getPerfis().stream()
	        .anyMatch(perfil -> perfil.getNome().equals("ORGANIZADOR"));

	    if (!jaEhOrganizador) {
	        usuario.getPerfis().add(organizador);
	        usuarioRepository.save(usuario);
	    }
	}
	
}
