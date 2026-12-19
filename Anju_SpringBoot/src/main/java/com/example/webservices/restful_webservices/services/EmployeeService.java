package com.example.webservices.restful_webservices.services;

import java.util.*;
import java.util.stream.Collectors;

import javax.print.attribute.HashDocAttributeSet;

import org.aspectj.weaver.patterns.ThisOrTargetAnnotationPointcut;
import org.hibernate.bytecode.internal.bytebuddy.PrivateAccessorException;
import org.hibernate.persister.entity.EntityNameUse.UseKind;
import org.modelmapper.ModelMapper;
import org.springframework.expression.spel.CodeFlow.FieldAdder;
import org.springframework.stereotype.Service;

import com.example.webservices.restful_webservices.dto.EmployeeDTO;
import com.example.webservices.restful_webservices.entities.EmployeeEntity;
import com.example.webservices.restful_webservices.exceptions.ResourceNotFoundException;
import com.example.webservices.restful_webservices.repositories.EmployeeRepository;

import ch.qos.logback.core.joran.conditional.ElseAction;

@Service
//in service layer itself we are converting entity data to DTO data;
public class EmployeeService {
	private final EmployeeRepository employeeRepository;
	// repo inside my service
	private final ModelMapper modelMapper;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
		this.modelMapper = new ModelMapper();

	}
	
//	  public EmployeeEntity getEmployeeById(Long id) { 
//		  EmployeeEntity employeeEntity= employeeRepository.findById(id).orElse(null); return
//	 employeeEntity; 
//		  }
	 

	// now to get EmployeeDTO we will use the same code;

	/*
	 * public EmployeeDTO getEmployeeById(Long id) { EmployeeEntity employeeEntity=
	 * employeeRepository.findById(id).orElse(null); //this is the one way to
	 * map(convert) Entity to DTO but the problem here is that //if say there are n
	 * numbers of entities so this will be really hectic. return new
	 * EmployeeDTO(employeeEntity.getId(), employeeEntity.getname(), null, null,
	 * null, null); }
	 */

	// another way is to use model Mapper;
	// with this we can convert any entity to DTO
	// model mapper is used to convert any other class to any object with common
	// fields.

	public EmployeeDTO getEmployeeById(Long id) {
		EmployeeEntity employeeEntity = employeeRepository.findById(id).orElse(null);
		// ModelMapper mapper=new ModelMapper();
		// Use directly from config class where bean of this is been created.

		return modelMapper.map(employeeEntity, EmployeeDTO.class);
		// this is mapped entity with DTO class.

	}
	/*
	 * public List<EmployeeEntity> getAllEmployees() { // TODO Auto-generated method
	 * stub
	 * 
	 * return employeeRepository.findAll(); }
	 */

	public List<EmployeeDTO> getAllEmployees() {
		// TODO Auto-generated method stub

		List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
		// now use streams to convert List of entity to DTO
		return employeeEntities.stream().map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
				.collect(Collectors.toList());
	}

	public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
		// TODO Auto-generated method stub
		return employeeRepository.saveAll(inputEmployee);
	}

	public EmployeeEntity getmaping() {
		return EmployeeEntity.getId();
	}


	public boolean isExistByEmployeeId(Long Id) {
		return employeeRepository.existsById(Id);
	}

	public boolean deleteEmpolyeeById(Long Id) {
		boolean exists = isExistByEmployeeId(Id);
		if (!exists) {
			throw new ResourceNotFoundException("Employee not found"+Id);
		}
		employeeRepository.deleteById(Id);
		return true;
	}

	public  EmployeeDTO updatePartialEmployeeId(Long Id,Map<String,Object>updates) {
		
		boolean exists=isExistByEmployeeId(Id);
		if(!exists) throw new ResourceNotFoundException("Employee not found"+Id);
		EmployeeEntity employeeEntity=employeeRepository.findById(Id).get();
		updates.forEach(field,value)->{
			Field fieldToBeUpdated=Reflections.
			
		};
			
		
	
		
	
		
		
		
	}

}
