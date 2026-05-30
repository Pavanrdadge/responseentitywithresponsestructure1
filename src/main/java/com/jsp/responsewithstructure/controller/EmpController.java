package com.jsp.responsewithstructure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.responsewithstructure.config.ResponseStructure;
import com.jsp.responsewithstructure.entity.Employee;
import com.jsp.responsewithstructure.service.EmpService;

@RestController
public class EmpController {

	@Autowired
	private EmpService service;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Employee>> save(@RequestBody Employee employee) {
		ResponseStructure<Employee> save = service.save(employee);
		return new ResponseEntity<ResponseStructure<Employee>>(save, HttpStatusCode.valueOf(201));
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Employee>> getById(@PathVariable int id)
	{
		ResponseStructure<Employee> responseStructure = service.findById(id);		
		return new ResponseEntity<ResponseStructure<Employee>>(responseStructure,HttpStatusCode.valueOf(200));
	}
	
	@PatchMapping("/edit/{id}/{salary}")
	public ResponseEntity<ResponseStructure<Employee>> editSalaryBasedOnId(@PathVariable int id,@PathVariable double salary)
	{
		ResponseStructure<Employee> responseStructure = service.updateSalaryById(id,salary);		
		return new ResponseEntity<ResponseStructure<Employee>>(responseStructure,HttpStatusCode.valueOf(200));	
	}
	
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<ResponseStructure<Employee>> removeBasedOnId(@PathVariable int id)
	{
		ResponseStructure<Employee> responseStructure = service.deleteById(id);		
		return new ResponseEntity<ResponseStructure<Employee>>(responseStructure,HttpStatusCode.valueOf(200));	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
