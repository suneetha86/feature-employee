package com.aja.employee.demo.dto;

import lombok.Data;

@Data
public class EmployeeDTO {

	private String name;
	private String email;
	private Double salary;
	
	private Long deptId;

}
