package com.employee.demo.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.demo.entity.EmployeeEntity;
import com.employee.demo.service.EmployeeService;



@RestController
public class EmployeeController {
	Logger logger = LoggerFactory.getLogger(EmployeeController.class);
@Autowired
EmployeeService employeeService;

@PostMapping(value="/addData")
public String addInfo(@RequestBody EmployeeEntity employeeEntity) {
	logger.info("Request recieved to add Employee : {}",employeeEntity.getName());
	return employeeService.addInfo(employeeEntity);
}

@PutMapping(value="/updateData")
public String updateData(@RequestBody EmployeeEntity employeeEntity) {
	logger.info("Request recieved to update Employee : {}",employeeEntity.getName());
	return employeeService.updateData(employeeEntity);
}

@PostMapping(value="/addBulkData")
public String addBulkData(@RequestBody List<EmployeeEntity> employeeEntity) {
	return employeeService.addBulkData(employeeEntity);
}
@PostMapping(value="/returnObject")
public EmployeeEntity returnObject(@RequestBody EmployeeEntity employeeEntity) {
	return employeeService.returnObject(employeeEntity);
}
@GetMapping(value="/getInfo")
public List<EmployeeEntity> getAll(){
	return employeeService.getAll();
}
@GetMapping(value="/getId/{id}")
public EmployeeEntity getId(@PathVariable int id) {
	return employeeService.getId(id);
}
@DeleteMapping(value="deleteId/{id}")
public String deleteId(@PathVariable int id) {
	return employeeService.deleteId(id);
}
@DeleteMapping(value="/deleteAll")
public String deleteAll() {
	return employeeService.deleteAll();
}
@GetMapping(value="/salaryRange/{from}/{to}")
public List<EmployeeEntity> salaryRange(@PathVariable("from") int salary1, @PathVariable("to") int salary2){
	return employeeService.salaryRange(salary1, salary2);
}
@GetMapping(value="/maxSalary")
public Integer maxSalary(EmployeeEntity employeeEntity) {
	return employeeService.maxSalary(employeeEntity);
}
@GetMapping(value="/secMaxSalary")
public Integer secMaxSalary(EmployeeEntity employeeEntity) {
	return employeeService.secMaxSalary(employeeEntity);
}
@GetMapping(value="/minSalary")
public Integer minSalary(EmployeeEntity employeeEntity) {
	return employeeService.minSalary(employeeEntity);
}
@GetMapping(value="/secMinSalary")
public Integer secMinSalary(EmployeeEntity employeeEntity) {
	return employeeService.secMinSalary(employeeEntity);
}
}
