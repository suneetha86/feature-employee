package com.aja.employee.demo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.employee.demo.entity.Department;
import com.aja.employee.demo.repo.DepartmentRepository;
import com.aja.employee.demo.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {
	
	@Autowired
    private DepartmentRepository deptRepo;
	@Override
	public Department create(Department dept) {
		// TODO Auto-generated method stub
		return deptRepo.save(dept);
	}
    

  
}
