package br.edu.ifce.eventif.model;

import java.time.LocalDateTime;   
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id; 
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn; 
import jakarta.persistence.OneToMany; 
import java.util.ArrayList; 
import java.util.List; 
import jakarta.validation.constraints.NotBlank; 
import jakarta.validation.constraints.Size; 
import jakarta.validation.constraints.NotNull; 
import jakarta.validation.constraints.Min; 
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Evento {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;  
	
	@NotBlank(message = "O título é obrigatório")
	@Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
	@Column(nullable = false, length = 150) 
	private String titulo;
	
	@NotBlank(message = "A descrição é obrigatória")
	@Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
	@Column(nullable = false, length = 255) 
	private String descricao; 
	
	@NotBlank(message = "O local é obrigatório")
	@Size(max = 150, message = "O local deve ter no máximo 150 caracteres")
	@Column(nullable = false, length = 150) 
	private String local; 
	
	@NotNull
	@Column(nullable = false)
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	private LocalDateTime dataInicio;

	@NotNull
	@Column(nullable = false)
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	private LocalDateTime dataFim;
	
	@NotNull
	@Min(1)
	@Column(nullable = false) 
	private Integer capacidade;  
	
	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private StatusEvento status;
	
	public String getDescricao() { 
		return descricao;
	} 
	
	public void setDescricao(String descricao) { 
		this.descricao = descricao; 
	}
	
	public String getLocal() { 
		return local;
	} 
	
	public void setLocal(String local) { 
		this.local = local;
	} 
	
	public Integer getCapacidade() { 
		return capacidade;
	} 
	
	public void setCapacidade(Integer capacidade) { 
		this.capacidade = capacidade;
	} 
	
	public String getTitulo() {
		return titulo;
	} 
	
	public void setTitulo(String titulo) { 
		this.titulo = titulo;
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
	
	public StatusEvento getStatus() {
	    return status;
	}

	public void setStatus(StatusEvento status) {
	    this.status = status;
	} 
	
	public Long getId() { 
		return id;
	} 
	
	public void setId(Long id) { 
		this.id = id;
	} 
	
	@NotNull(message = "O organizador é obrigatório")
	@ManyToOne
	@JoinColumn(name = "organizador_id", nullable = false)
	private Usuario organizador;
	
	@NotNull(message = "A categoria é obrigatória")
	@ManyToOne
	@JoinColumn(name = "categoria_id", nullable = false)
	private Categoria categoria;
	
	@OneToMany(mappedBy = "evento") 
	private List<Atividade> atividades = new ArrayList<>(); 
	
	@OneToMany(mappedBy = "evento") 
	private List<Inscricao> inscricoes = new ArrayList<>(); 
	
	public Usuario getOrganizador() {  
		return organizador;
	}  
	
	public void setOrganizador(Usuario organizador) { 
		this.organizador = organizador;
	}
	
	public Categoria getCategoria() { 
		return categoria;
	} 
	
	public void setCategoria(Categoria categoria) { 
		this.categoria = categoria;
	}
	
	public List<Atividade> getAtividades() {
	    return atividades;
	}  
	
	public void setAtividades(List<Atividade> atividades) { 
		this.atividades = atividades;
	}
	
	public List<Inscricao> getInscricoes(){ 
		return inscricoes;
	} 
	
	public void setInscricoes(List<Inscricao> inscricoes){ 
		this.inscricoes = inscricoes;
	}
	
	public Evento() { 
		
	}
}
