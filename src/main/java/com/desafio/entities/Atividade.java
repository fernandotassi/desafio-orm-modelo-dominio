package com.desafio.entities;

import java.util.Objects;
import java.util.*;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_atividade")
public class Atividade 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome; 
	@Column(columnDefinition = "TEXT")
	private String descricao;
	private Double preco;
	
	@OneToMany(mappedBy = "atividade")
	private List<Bloco> blocos = new ArrayList<>();
	
	@ManyToOne()
	@JoinColumn(name = "categoria_id")
	private Categoria categoria;
	
	@ManyToMany
	@JoinTable(name = "tb_atividade_participante", joinColumns = @JoinColumn(name = "id_atividade"),
	            inverseJoinColumns = @JoinColumn(name = "id_participante"))
	private Set<Participante> participantes = new HashSet<>();
	
	public Atividade(){}
	public Atividade(Integer id, String nome, String descricao, Double preco)
	{this.id = id; this.nome = nome; this.descricao = descricao; this.preco = preco;}
	
	public Integer getId(){return id;}
	public void setId(Integer id){this.id = id;}
	public String getNome(){return nome;}
	public void setNome(String nome){this.nome = nome;}
	public String getDescricao(){return descricao;}
	public void setDescricao(String descricao){this.descricao = descricao;}
	public Double getPreco(){return preco;}
	public void setPreco(Double preco){this.preco = preco;}
	public List<Bloco> getBlocos(){return blocos;}
	public Categoria getCategoria(){return categoria;}
	public void setCategoria(Categoria categoria){this.categoria = categoria;}
	public Set<Participante> getParticipantes(){return participantes;}
	
	@Override
	public int hashCode(){return Objects.hash(id);}
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Atividade other = (Atividade) obj;
		return Objects.equals(id, other.id);
	}
}
