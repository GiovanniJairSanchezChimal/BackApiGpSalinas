package com.mx.ApiGpSalinas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiGpSalinas.entity.Grid;
import com.mx.ApiGpSalinas.service.GridService;

@RestController
@RequestMapping(path="ApiGpSalinas")
@CrossOrigin
public class GridWs {
	@Autowired
	GridService gridService;
	
	//http://localhost:9000/ApiGpSalinas/mostrar
	@GetMapping(path="mostrar")
	public ResponseEntity<List<Grid>>mostrar(){
		return new ResponseEntity<List<Grid>>(gridService.mostrar(), HttpStatus.CREATED);
	}
	

}
