package com.employee.demo.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.demo.dao.EmployeeDao;
import com.employee.demo.entity.EmployeeEntity;
@Service
public class EmployeeService {
	Logger logger=LoggerFactory.getLogger(EmployeeService.class);
	@Autowired
	EmployeeDao employeeDao;
	
	public String addInfo(EmployeeEntity employeeEntity) {
		logger.info("Coming to service to add Employee : {}",employeeEntity.getName());
		return employeeDao.addInfo(employeeEntity);
	}
	public String updateData(EmployeeEntity employeeEntity) {
		logger.info("coming to service to update Employee : {}",employeeEntity.getName());
		return employeeDao.updateData(employeeEntity);
	}
	public String addBulkData(List<EmployeeEntity> employeeEntity) {
		logger.info("Coming to Service Class to add bulk data");
		return employeeDao.addBulkData(employeeEntity);
	}
	public EmployeeEntity returnObject(EmployeeEntity employeeEntity) {
		return employeeDao.returnObject(employeeEntity);
	}
	public List<EmployeeEntity> getAll() {
		return employeeDao.getAll();
	}
	public EmployeeEntity getId(int id) {
		return employeeDao.getId(id);
	}
	public String deleteId(int id) {
		return employeeDao.deleteId(id);
	}
	public String deleteAll() {
		return employeeDao.deleteAll();
	}
	public List<EmployeeEntity> salaryRange(int salary1, int salary2){
		return employeeDao.salaryRange(salary1,salary2);
	}
	public Integer maxSalary(EmployeeEntity employeeEntity) {
		return employeeDao.maxSalary(employeeEntity);
	}
	public Integer secMaxSalary(EmployeeEntity employeeEntity) {
		return employeeDao.secMaxSalary(employeeEntity);
	}
	public Integer minSalary(EmployeeEntity employeeEntity) {
		return employeeDao.minSalary(employeeEntity);
	}
	public Integer secMinSalary(EmployeeEntity employeeEntity) {
		return employeeDao.secMinSalary(employeeEntity);
	}
}
