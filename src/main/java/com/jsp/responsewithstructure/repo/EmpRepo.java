package com.jsp.responsewithstructure.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.responsewithstructure.entity.Employee;

public interface EmpRepo extends JpaRepository<Employee, Integer>
{
   
}
