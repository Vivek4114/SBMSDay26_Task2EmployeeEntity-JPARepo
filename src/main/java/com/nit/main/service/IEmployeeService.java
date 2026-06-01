package com.nit.main.service;

import java.util.List;

import com.nit.main.entity.Employee;

public interface IEmployeeService {
	
	
	public void addEmployee(Employee emp);
	
	public void addMultipleEmployee(List<Employee> List);
	
	public void findEmployeeById(Long id);
	
	public void getAllEmployee();
	
	public void deleteEmployeeById(Long id);
	
	public void deleteAllEmploye();
	
	public void countEmployee();
	
	public void checkEmployExistence(Long id);
	
	public void SortEmployeeBySalary(Boolean flag, String ...name);
	
	public void sortEmployeeByName(int pageNo, int pageSize, Boolean flag, String... colName);
	
	public void  FetchAllEmployee(int pageSize);
	
	
	

}
