package br.edu.ifce.eventif.model; 

import java.time.LocalDateTime;
import jakarta.persistence.Column; 
import jakarta.persistence.Id; 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.ManyToOne; 
import jakarta.persistence.JoinColumn; 
import jakarta.persistence.EnumType; 
import jakarta.persistence.Enumerated; 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Atividade { 
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	@NotBlank(message = "O título é obrigatório")
	@Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
	@Column(nullable = false, length = 150) 
	private String titulo; 
	
	@NotBlank(message = "A descrição é obrigatória")
	@Size(max = 255, message = "A descricao deve ter no máximo 255 caracteres")
	@Column(nullable = false, length = 255) 
	private String descricao; 
	
	@NotNull
	@Column(nullable = false)
	private LocalDateTime dataInicio;  
	
	@NotNull
	@Column(nullable = false) 
	private LocalDateTime dataFim;  
	
	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)  
	private TipoAtividade tipo;    
	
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
	
	public String getTitulo() { 
		return titulo;
	}  
	
	public void setTitulo(String titulo) { 
		this.titulo = titulo;
	} 
	
	public String getDescricao() { 
		return descricao;
	} 
	
	public void setDescricao(String descricao) { 
		this.descricao = descricao;
	}
	
	public LocalDateTime getDataInicio() { 
		return dataInicio;
	} 
	
	public void setDataInicio(LocalDateTime dataInicio) { 
		this.dataInicio = dataInicio;
	} 
	
	public LocalDateTime getDataFim() { 
		return dataFim;
	} 
	
	public void setDataFim(LocalDateTime dataFim) { 
		this.dataFim = dataFim;
	}
	
	public TipoAtividade getTipo() { 
		return tipo;
	} 
	
	public void setTipo(TipoAtividade tipo) { 
		this.tipo = tipo;
	}
 
	public Atividade() { 
		 
	} 
	
	public Evento getEvento() {
	    return evento;
	}

	public void setEvento(Evento evento) {
	    this.evento = evento;
	}
}
