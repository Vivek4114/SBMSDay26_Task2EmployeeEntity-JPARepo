package com.nit.main.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import com.nit.main.entity.Employee;
import com.nit.main.service.EmployeeService;

@Controller
public class EmployeeController {

	@Autowired
	EmployeeService service;

	public void addEmployee(Employee emp) {
		service.addEmployee(emp);
	}

	public void addMultipleEmployee(List<Employee> list) {
		service.addMultipleEmployee(list);
	}

	public void findEmployeeById(Long id) {
		service.findEmployeeById(id);
	}

	public void getAllEmployee() {
		service.getAllEmployee();
	}

	public void deleteEmployeeById(Long id) {
		service.deleteAllEmploye();
	}

	public void deleteAllEmploye() {
		service.deleteAllEmploye();
	}

	public void countEmployee() {
		service.countEmployee();
	}

	public void checkEmployExistence(Long id) {
		service.checkEmployExistence(id);
	}

	public void sortEmployeeBySalary(Boolean flag, String... name) {
		service.SortEmployeeBySalary(flag, name);
	}

	public void sortEmployeeByName(int pageNo, int pageSize, Boolean flag, String... colName) {
		service.sortEmployeeByName(pageNo, pageSize, flag, colName);
	}

	public void FetchAllEmployee(int pageSize) {
		service.FetchAllEmployee(pageSize);
	}

}
