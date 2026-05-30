package com.jsp.responsewithstructure.config;

import java.time.LocalDate;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jsp.responsewithstructure.entity.Employee;

@ControllerAdvice
@ResponseBody
public class ExceptionHandlerConfig {

	@ExceptionHandler(exception = ResourceAlreadyExistException.class)
	public ResponseEntity<ResponseStructure<Employee>> handleResourceAlreadyExistException(ResourceAlreadyExistException ex)
	{
	    ResponseStructure<Employee> resp=new ResponseStructure<>();
	    resp.setStatusCode(500);
	    resp.setData(null);
	    resp.setMessage(ex.getMessage());
	    resp.setDate(LocalDate.now());
	    
	    return new ResponseEntity<ResponseStructure<Employee>>(resp,HttpStatusCode.valueOf(500));
	}
	
	@ExceptionHandler(exception = ResourceNotFoundException.class)
	public ResponseEntity<ResponseStructure<Employee>> handleResourceNotFoundException(ResourceNotFoundException ex)
	{
		ResponseStructure<Employee> resp=new ResponseStructure<>();
	    resp.setStatusCode(500);
	    resp.setData(null);
	    resp.setMessage(ex.getMessage());
	    resp.setDate(LocalDate.now());
	    
	    return new ResponseEntity<ResponseStructure<Employee>>(resp,HttpStatusCode.valueOf(500));
	}
	
	
	
	
	
	
	
	
	
	
}
