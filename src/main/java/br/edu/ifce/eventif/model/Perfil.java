package br.edu.ifce.eventif.model; 

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;  
import jakarta.persistence.Id; 
import jakarta.persistence.Column; 
import jakarta.validation.constraints.NotBlank; 
import jakarta.validation.constraints.Size;

@Entity
public class Perfil { 
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
	
	@NotBlank(message = "O nome é obrigatório") 
	@Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
	@Column(nullable = false, unique = true,  length = 100)
	private String nome; 
	
	@NotBlank(message = "A descrição é obrigatória") 
	@Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
	@Column(nullable = false, length = 255) 
	private String descricao; 
	
	public String getNome() { 
		return nome; 
	} 
	
	public void setNome(String nome) { 
		this.nome = nome;
	} 
	
	public String getDescricao() { 
		return descricao;
	} 
	
	public void setDescricao(String descricao) { 
		this.descricao = descricao; 
	} 
	
	public Long getId() { 
		return id;
	} 
	
	public void setId(Long id) { 
		this.id = id;
	} 
	
	public Perfil() {
		
	}
	

}
