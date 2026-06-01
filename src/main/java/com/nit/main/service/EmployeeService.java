package com.nit.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import com.nit.main.entity.Employee;
import com.nit.main.repository.EmployeeRepo;

@Service
public class EmployeeService implements IEmployeeService {
	@Autowired
	EmployeeRepo repo;

	@Override
	public void addEmployee(Employee emp) {
		repo.save(emp);
	}

	@Override
	public void addMultipleEmployee(List<Employee> list) {
		repo.saveAll(list);
	}

	@Override
	public void findEmployeeById(Long id) {
		Optional<Employee> byId = repo.findById(id);
		if (byId.isPresent()) {
			System.out.println("Employee is Found : " + byId.get());
		} else {
			System.out.println("Employee is not Found");
		}
	}

	@Override
	public void getAllEmployee() {
		List<Employee> all = repo.findAll();
		all.forEach(System.out::println);
	}

	@Override
	public void deleteEmployeeById(Long id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			System.out.println("Employee is deleted successfully");
		} else {
			System.out.println(id + "is not Exist");
		}
	}

	@Override
	public void deleteAllEmploye() {
		if (repo.count() > 1) {
			repo.deleteAll();
			System.out.println("All Employee is deleted Successfully");
		} else {
			System.out.println("any employee is not present..");
		}
	}

	@Override
	public void countEmployee() {		 
		System.out.println("Total employee is : "+ repo.count());
	}

	@Override
	public void checkEmployExistence(Long id) { 
		boolean existsById = repo.existsById(id);	
		if(existsById) {
			Optional<Employee> byId = repo.findById(id);
			System.out.println("Employee is : "+ byId.get());
		}
		else {
			System.out.println("Employee is not Found");
		}
	}

	@Override
	public void SortEmployeeBySalary(Boolean flag, String... name) {		 
		Sort sort = Sort.by(flag?Direction.ASC:Direction.DESC, name);		
		List<Employee> all = repo.findAll(sort);
		all.forEach(System.out::println);

	}

	@Override
	public void sortEmployeeByName(int pageNo, int pageSize, Boolean flag, String... colName) {
		Pageable pageable = PageRequest.of(pageNo, pageSize, flag?Direction.ASC:Direction.DESC, colName);	
		repo.findAll(pageable).getContent().forEach(System.out::println);
	}

	@Override
	public void FetchAllEmployee(int pageSize) {		
		Pageable pageable = PageRequest.ofSize(pageSize);		
		repo.findAll(pageable).forEach(System.out::println);;
	}

}
