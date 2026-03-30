package com.aja.employee.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aja.employee.demo.dto.EmployeeDTO;
import com.aja.employee.demo.entity.Department;
import com.aja.employee.demo.entity.Employee;
import com.aja.employee.demo.exception.ResourseNotFoundException;
import com.aja.employee.demo.repo.DepartmentRepository;
import com.aja.employee.demo.repo.EmployeeRepository;
import com.aja.employee.demo.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository empRepo;
	
	@Autowired
	private DepartmentRepository deptRepo;
	
	
	//POST

	@Override
	public Employee create(EmployeeDTO dto) {

		Department dept = deptRepo.findById(dto.getDeptId())

.orElseThrow(()-> new ResourseNotFoundException("department not found"));
		
		Employee emp = new Employee();
		
		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setSalary(dto.getSalary());
		emp.setDepartment(dept);
		emp.setDeleted(false);
		return empRepo.save(emp);
	}

	
	
	
	//GET ALL
	@Override
	public List<Employee> getAll() {
		
		return empRepo.findByDeletedFalse();
	}

	
	
	//GET BY ID
	
	
	@Override
	public Employee getById(Long id) {
		// TODO Auto-generated method stub
		return empRepo.findByIdAndDeletedFalse(id)
				.orElseThrow(()->new ResourseNotFoundException("Employe not found"));
	}

	
	
	
	//UPDATE
	
	
	@Override
	public Employee update(Long id, EmployeeDTO dto) {
		Employee emp=getById(id);
		Department dept = deptRepo.findById(dto.getDeptId())
				.orElseThrow(()->new ResourseNotFoundException("Department not found"));
		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setSalary(dto.getSalary());
		emp.setDepartment(dept);
		return empRepo.save(emp);
	}

	
	
	
	//SOFTDELETE
	
	
	@Override
	public void softdelete(Long id) {
		Employee emp=getById(id);
		emp.setDeleted(true);
		 
		  empRepo.save(emp);
	}

}
