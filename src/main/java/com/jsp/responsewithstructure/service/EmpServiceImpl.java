package com.jsp.responsewithstructure.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.responsewithstructure.config.ResourceAlreadyExistException;
import com.jsp.responsewithstructure.config.ResourceNotFoundException;
import com.jsp.responsewithstructure.config.ResponseStructure;
import com.jsp.responsewithstructure.entity.Employee;
import com.jsp.responsewithstructure.repo.EmpRepo;

@Service
public class EmpServiceImpl implements EmpService {
	@Autowired
	private EmpRepo repo;

	@Override
	public ResponseStructure<Employee> save(Employee employee) {

		ResponseStructure<Employee> resp = new ResponseStructure<Employee>();

		if (repo.existsById(employee.getId())) {
			throw new ResourceAlreadyExistException(employee.getId() + " Employee object is Present");
		} else {
			repo.save(employee);
			resp.setData(employee);
			resp.setDate(LocalDate.now());
			resp.setStatusCode(201);
			resp.setMessage(null);
		}
		return resp;
	}

	@Override
	public ResponseStructure<Employee> findById(int id) {

		ResponseStructure<Employee> resp = new ResponseStructure<Employee>();

		if (!repo.existsById(id))
			throw new ResourceNotFoundException("Resource Not Exist With Id: " + id);
		else {
			Employee employee = repo.findById(id).get();
			resp.setData(employee);
			resp.setDate(LocalDate.now());
			resp.setStatusCode(200);
			resp.setMessage(null);

		}

		return resp;
	}

	@Override
	public ResponseStructure<Employee> updateSalaryById(int id, double salary) {
		ResponseStructure<Employee> resp = new ResponseStructure<Employee>();

		if (!repo.existsById(id))
			throw new ResourceNotFoundException("Resource Not Exist With Id: " + id);
		else {
			Employee employee = repo.findById(id).get();
			employee.setSalary(salary);
			repo.save(employee);
			
			resp.setData(employee);
			resp.setDate(LocalDate.now());
			resp.setStatusCode(200);
			resp.setMessage(null);

		}

		return resp;
	}

	@Override
	public ResponseStructure<Employee> deleteById(int id) {
		
		ResponseStructure<Employee> resp = new ResponseStructure<Employee>();

		if (!repo.existsById(id))
			throw new ResourceNotFoundException("Resource Not Exist With Id: " + id);
		else {
			Employee employee = repo.findById(id).get();
			repo.delete(employee);
			
			resp.setData(employee);
			resp.setDate(LocalDate.now());
			resp.setStatusCode(200);
			resp.setMessage(null);

		}

		return resp;
		
	}

}
