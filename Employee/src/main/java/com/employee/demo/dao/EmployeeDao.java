package com.employee.demo.dao;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.demo.entity.EmployeeEntity;
import com.employee.demo.repo.Employeerepo;

@Repository
public class EmployeeDao {
	Logger logger = LoggerFactory.getLogger(EmployeeDao.class);
	@Autowired
	Employeerepo employeerepo;
	public String addInfo(EmployeeEntity employeeEntity) {
		logger.info("Save the Employee : {}",employeeEntity.getName());
		employeerepo.save(employeeEntity);
		return "data added to Database";
	}
	public String updateData(EmployeeEntity employeeEntity) {
		logger.info("update the employee : {}",employeeEntity.getName());
		System.out.println("Coming to DAO Class using sysout");
		employeerepo.save(employeeEntity);
		return "data updated to Database";
	}
	public String addBulkData(List<EmployeeEntity> employeeEntity) {
		employeerepo.saveAll(employeeEntity);
		return "data deleted from Database";
	}
	public EmployeeEntity returnObject(EmployeeEntity employeeEntity) {
		return employeerepo.save(employeeEntity);
	}
	public List<EmployeeEntity> getAll(){
		return employeerepo.findAll();
	}
	public EmployeeEntity getId(int id) {
		return employeerepo.findById(id).get();
	}
	public String deleteId(int id) {
		logger.warn("delete the employee id : {}",id);
		employeerepo.deleteById(id);
		return "Data Deleted from database";
	}
	public String deleteAll() {
		employeerepo.deleteAll();
		return "Data is completely deleted";
	}
	public List<EmployeeEntity> salaryRange(int salary1, int salary2){
		return employeerepo.salaryRange(salary1,salary2);
	}
	public Integer maxSalary(EmployeeEntity employeeEntity) {
		return employeerepo.maxSalary(employeeEntity);
	}
	public Integer secMaxSalary(EmployeeEntity employeeEntity) {
		return employeerepo.secMaxSalary(employeeEntity);
	}
	public Integer minSalary(EmployeeEntity employeeEntity) {
		return employeerepo.minSalary(employeeEntity);
	}
	public Integer secMinSalary(EmployeeEntity employeeEntity) {
		return employeerepo.secMinSalary(employeeEntity);
	}
}
