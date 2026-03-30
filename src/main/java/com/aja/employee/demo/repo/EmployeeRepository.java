package com.aja.employee.demo.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aja.employee.demo.entity.Department;
import com.aja.employee.demo.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	List<Employee> findByDeletedFalse();

	
	Optional<Employee> findByIdAndDeletedFalse(Long id);

}
