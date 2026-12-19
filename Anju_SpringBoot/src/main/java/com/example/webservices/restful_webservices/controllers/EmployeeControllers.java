package com.example.webservices.restful_webservices.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.webservices.restful_webservices.dto.EmployeeDTO;
import com.example.webservices.restful_webservices.entities.EmployeeEntity;
import com.example.webservices.restful_webservices.exceptions.ResourceNotFoundException;
import com.example.webservices.restful_webservices.repositories.EmployeeRepository;
import com.example.webservices.restful_webservices.services.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Employee")
//this is the parent mapping so url with start from localhost:8080/Employee
//now we can add whatever mappping we needed in the below methods and this mapping(for employee) will be fixed.

public class EmployeeControllers {
	private final EmployeeService employeeservice;

	public EmployeeControllers(EmployeeService employeeservice) {
		super();
		this.employeeservice = employeeservice;
	}


	// @GetMapping(path="/getmessage")
//	public String secretMessage() {
//		return "get secret message";
//	}
	@GetMapping("/{employeeid}")
	// @GetMapping(path= "/Employee/{employeeid}")
	// or @GetMapping( "/Employee/{employeeid}")
	// Theory: @PathVariable is used to pass the mandatory data in the url like
	// :localhost:8080/Employee/1244

	public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeid") Long id) {

		// return new EmployeeDTO(1244,12,"Abhi","abhi@gamil",LocalDate.of(2024, 10,
		// 12),true);
		// return employeeservice.getEmployeeById(Id);
		// return new EmployeeDTO();
		Optional<EmployeeDTO> employeeDTO = employeeservice.getEmployeeById(id);
		return employeeDTO.map(employeeDTO1 -> ResponseEntity.ok(employeeDTO1))
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
	}
	// (@PathVariable Long employeeid) can also be written as
	// (@PathVariable(name=employeeid) Long id(custom name))
	// same for @RequestParam

	@GetMapping()
	// @GetMapping(path= "Employee")
	// Theory:@RequestParam is used to pass not mandatory data which can be used in
	// the url or without which also url will work fine
	// localhost:8080/Employee?age=12%20&%20sortBy=name

	public List<EmployeeDTO> getAllEmployees(@RequestParam(required = false) Integer age,
			@RequestParam(required = false) String sortBy) {
		return employeeservice.getAllEmployees();
	}

	@PostMapping
	public ResponseEntity<EmployeeDTO> createNewEmployee(@RequestBody @Valid EmployeeDTO inputEmployee) {
		EmployeeDTO savedEmployee = employeeservice.createNewEmployee(inputEmployee);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);

	}
	// this is a customize exception handler that works only with the controller
	// class

//	@ExceptionHandler(NoSuchElementException.class)
//	public ResponseEntity<String> handlerEmployeeNotFound(NoSuchElementException exception) {
//		return new ResponseEntity<>("Employee not found",HttpStatus.NOT_FOUND);
//		
//		
//	}

	// @RequestBody is used to when we want to pass json,xml or any other type of
	// data in the url using postman not just the regular java pojo variables
//	@PutMapping
//	//when we want to update the whole data rather than updating just 1 field like id.
//	public EmployeeDTO updateEmplo`yeeByid(@RequestBody EmployeeDTO inputEmployee) {
//		
//		inputEmployee.setId(100L);
//		return inputEmployee;
//	}

	@PutMapping(path = "/{employeeId}")
	public public EmployeeDTO updateEmployeeById(@RequestBody EmployeeDTO employeeDTO, @PathVariable Long employeeId) {
		return employeeservice.updateEmployeeById(employeeId, employeeDTO);
	}

	// @patch when 1 or 2 mappings are needed to change
	@DeleteMapping(path = "/{employeeId}")

	public boolean deleteEmployeeById(@PathVariable Long employeeId) {
		employeeservice.deleteEmployeeById(employeeId);
	}

	@PatchMapping(path="/{employeeid}")
	//we donot want to use DTO as there could be fields which are null which will also get updated
	//so only pass those fileds which you really want to update
	public EmployeeDTO updatePartialEmployeeById(@RequestBody Map<String,Object> updates,   @PathVariable Long employeeId) {
	    //return employeeservice.updatePartialEmployeeById(employeeId);
		boolean exists=EmployeeRepository.
	}

}
