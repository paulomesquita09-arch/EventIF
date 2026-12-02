package br.edu.ifce.eventif.model; 

import jakarta.persistence.Entity;   
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;  
import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.OneToMany; 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size; 
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;

@Entity
public class Usuario {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	@NotBlank(message = "O nome é obrigatório")
	@Size(max = 100, message = "O nome deve ter no máximo 100 caracteres") 
	@Column(nullable = false, length = 100)
	private String nome;
	
	@NotBlank(message = "O e-mail é obrigatório")
	@Email(message = "Informe um e-mail válido")
	@Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

	@NotBlank(message = "A senha é obrigatória.")
	@Size(min = 8, message = "A senha deve ter pelo menos 8 caracteres.")
	@Column(nullable = false)
	private String senha;

    @Column(nullable = false)
    private boolean ativo = true;  
    
    public String getNome(){
    	return nome;
    } 
    
    public void setNome(String nome) {
        this.nome = nome;
    } 
    
    public String getEmail() { 
    	return email;
    } 
    
    public void setEmail(String email){ 
    	this.email = email;
    } 
    
    public String getSenha() { 
    	return senha;
    } 
    
    public void setSenha(String senha) { 
    	this.senha = senha;
    } 
    
    public boolean isAtivo() { 
    	return ativo; 
    } 
    
    public void setAtivo(boolean ativo) { 
    	this.ativo = ativo; 
    }
   
    public Long getId() { 
    	return id;
    } 
    
    public void setId(Long id) { 
    	this.id = id;
    }   
    
    @OneToMany(mappedBy = "organizador")
    private List<Evento> eventos = new ArrayList<>(); 
    
    @ManyToMany
    @JoinTable(
        name = "usuario_perfil",
        joinColumns = @JoinColumn(name = "usuario_id"),
        inverseJoinColumns = @JoinColumn(name = "perfil_id")
    )
    private List<Perfil> perfis = new ArrayList<>(); 
    
    public List<Perfil> getPerfis() {
        return perfis;
    }

    public void setPerfis(List<Perfil> perfis) {
        this.perfis = perfis;
    }
     
    public Usuario() { 
    	
    } 
    
}