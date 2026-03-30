package com.aja.employee.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aja.employee.demo.dto.EmployeeDTO;
import com.aja.employee.demo.entity.Employee;

@Service
public interface EmployeeService {
	Employee create(EmployeeDTO dto);//POST
	
	List<Employee>getAll();//GET
	
	Employee getById(Long id);//GET BY ID
	
	Employee update(Long id,EmployeeDTO dto);//UPDATE
	
	void softdelete(Long id);// SOFT DELETE
	
	

}
