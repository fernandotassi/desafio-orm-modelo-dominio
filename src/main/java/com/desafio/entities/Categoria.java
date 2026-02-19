package com.desafio.entities;

import java.util.Objects;
import java.util.*;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_categoria")
public class Categoria 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String descricao;
	
	@OneToMany(mappedBy = "categoria")
	private List<Atividade> atividades = new ArrayList<>();
	
	public Categoria(){}
	public Categoria(Integer id, String descricao)
	{this.id = id; this.descricao = descricao;}
	
	public Integer getId(){return id;}
	public void setId(Integer id){this.id = id;}
	public String getDescricao(){return descricao;}
	public void setDescricao(String descricao){this.descricao = descricao;}
	public List<Atividade> getAtividades(){return atividades;}
	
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
		Categoria other = (Categoria) obj;
		return Objects.equals(id, other.id);
	}	
}
