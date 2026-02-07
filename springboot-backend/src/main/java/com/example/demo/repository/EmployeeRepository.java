package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;

// JPA Repository Basically Exposes Code Methods like Save,Find by id,Delete etc
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	
}
