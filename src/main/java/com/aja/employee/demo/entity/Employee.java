	package com.aja.employee.demo.entity;
	
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.JoinColumn;
	import jakarta.persistence.ManyToOne;
	import jakarta.persistence.Table;
	import lombok.AllArgsConstructor;
	import lombok.Data;
	import lombok.NoArgsConstructor;
	
	@Entity
	@Table(name="employees")
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	
	public class Employee {
		
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
		
//	private Long id;
	private Long id;
	private String name;
	private String email;
	private Double salary;
	
	
	private boolean deleted = false;//SOFT DELETE
	
	@ManyToOne
	@JoinColumn(name = "dept_id") // ✅ FIXED
	private Department department;
	
	
	}
	
	
	
