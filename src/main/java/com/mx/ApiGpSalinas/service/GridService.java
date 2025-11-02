package com.mx.ApiGpSalinas.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mx.ApiGpSalinas.repository.GridRepository;
import com.mx.ApiGpSalinas.entity.Grid;

@Service
public class GridService {
	@Autowired
	GridRepository gridRepository;
	@Transactional(readOnly=true)
	public List<Grid>mostrar(){
		return gridRepository.findAll();
	}
}
