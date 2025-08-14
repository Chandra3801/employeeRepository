package com.employee.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.demo.entity.EmployeeEntity;

public interface Employeerepo extends JpaRepository<EmployeeEntity,Integer>{
	@Query(value="select * from employee_details where salary> ? and salary<?", nativeQuery = true)
	List<EmployeeEntity> salaryRange(int salary1, int salary2);
	
	@Query(value="select salary from employee_details where salary=(select Max(salary) from employee_details)", nativeQuery = true)
	Integer maxSalary(EmployeeEntity employeeEntity);
	
	@Query(value="select Max(salary) from employee_details where salary<(select MAX(salary) from employee_details)",nativeQuery=true)
	Integer secMaxSalary(EmployeeEntity employeeEntity);
	
	@Query(value="select salary from employee_details where salary=(select Min(salary) from employee_details)", nativeQuery = true)
	Integer minSalary(EmployeeEntity employeeEntity);
	
	@Query(value="select MIN(salary) from employee_details where salary>(select MIN(salary) from employee_details)",nativeQuery=true)
	Integer secMinSalary(EmployeeEntity employeeEntity);
}
