package com.jsp.responsewithstructure.service;

import com.jsp.responsewithstructure.config.ResponseStructure;
import com.jsp.responsewithstructure.entity.Employee;

public interface EmpService {

	ResponseStructure<Employee> save(Employee employee);
	ResponseStructure<Employee> findById(int id);
	ResponseStructure<Employee> updateSalaryById(int id,double salary);
	ResponseStructure<Employee> deleteById(int id);
}
