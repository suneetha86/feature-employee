package com.aja.employee.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aja.employee.demo.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
