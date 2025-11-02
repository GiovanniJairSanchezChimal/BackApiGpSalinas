package com.mx.ApiGpSalinas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="Grid")
@Data
public class Grid {
	
	@Id
	@Column(name="ID")
	private Integer idGrid;
	
	@Column(name="ITEM")
	private String item;
	
	@Column(name="PADRE")
	private Integer padre;
	
	@Column(name="ACCESO")
	private Integer acceso;
	
	@Column(name="RUTA")
	private String ruta;
}
