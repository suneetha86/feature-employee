package com.aja.employee.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aja.employee.demo.entity.Department;
import com.aja.employee.demo.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
	
	@Autowired
    private DepartmentService service;
	
	  @PostMapping("/create")
	    public Department create(@RequestBody Department dept) {
	        return service.create(dept);
	    }

}


    

  
