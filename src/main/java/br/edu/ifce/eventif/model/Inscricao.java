package br.edu.ifce.eventif.model;

import jakarta.persistence.Column;  
import jakarta.persistence.Entity; 
import jakarta.persistence.Id; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType;  
import java.time.LocalDateTime;
import jakarta.persistence.ManyToOne; 
import jakarta.persistence.JoinColumn;  
import jakarta.validation.constraints.NotNull;

@Entity
public class Inscricao { 
	
	@Id  
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	@NotNull
	@Column(nullable = false) 
	private LocalDateTime dataInscricao; 
	
	@Column(nullable = false) 
	private boolean presente; 
	
	@NotNull
	@ManyToOne
	@JoinColumn(nullable = false, name = "usuario_id") 
	private Usuario usuario;
	
	@NotNull
	@ManyToOne
	@JoinColumn(nullable = false, name = "evento_id") 
	private Evento evento;  
	
	public Long getId() { 
		return id;
	} 
	
	public void setId(Long id) { 
		this.id = id; 
	} 
	
	public LocalDateTime getDataInscricao() { 
		return dataInscricao;
	} 
	
	public void setDataInscricao(LocalDateTime dataInscricao) { 
		this.dataInscricao = dataInscricao;
	}  
	
	public boolean isPresente() { 
		return presente;
	} 
	
	public void setPresente(boolean presente) { 
		this.presente = presente;
	} 
	
	public Usuario getUsuario() { 
		return usuario;
	} 
	
	public void setUsuario(Usuario usuario) { 
		this.usuario = usuario;
	} 
	
	public Evento getEvento() { 
		return evento;
	} 
	
	public void setEvento(Evento evento) { 
		this.evento = evento; 
	}
	
	public Inscricao() { 
		
	}
	

}
