package com.aja.employee.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aja.employee.demo.dto.EmployeeDTO;
import com.aja.employee.demo.entity.Employee;
import com.aja.employee.demo.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	
@PostMapping("/create")	
public Employee create (@RequestBody  EmployeeDTO dto) {
return service.create(dto);
	
}


@GetMapping("/fetch")
public List<Employee>getAll(){
	
	return service.getAll();
}


@GetMapping("/{id}")
public Employee getById(@PathVariable  Long id) {
	
	return service.getById(id);
}

@PutMapping("/{id}")
public Employee update(@PathVariable  Long id,@RequestBody  EmployeeDTO dto) {
	
	
	return service.update(id,dto);
}


@DeleteMapping("{id}")
public String delete(@PathVariable  Long id) {
	 service.softdelete(id);
	 return "Employee soft deleted successfully";
}



}
