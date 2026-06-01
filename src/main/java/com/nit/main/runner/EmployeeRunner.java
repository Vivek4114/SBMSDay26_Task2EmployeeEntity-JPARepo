package com.nit.main.runner;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.main.controller.EmployeeController;
import com.nit.main.entity.Employee;

@Component
public class EmployeeRunner implements CommandLineRunner {
	
	@Autowired
	EmployeeController control;

	@Override
	public void run(String... args) throws Exception {

		Scanner sc = new Scanner(System.in);
		int choice = 0;

		do {

			System.out.println("Enter 1 For Add Employee : ");
			System.out.println("Enter 2 For Add Multiple Employee : ");
			System.out.println("Enter 3 For Find Employee By Id : ");
			System.out.println("Enter 4 For  Get All Employee : ");
			System.out.println("Enter 5 For Delete Employee By Id : ");
			System.out.println("Enter 6 For Delete All Employee : ");
			System.out.println("Enter 7 For  Count All Employee : ");
			System.out.println("Enter 8 For  Check Employee Exist or not  : ");
			System.out.println("Enter 9 For Sort  Employee By Salary: ");
			System.out.println("Enter 10 For Sort Employee By Name : ");
			System.out.println("Enter 11 For Fetch All Employee : ");
			System.out.println("Enter 12 For Exit : ");
			choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1: {
				
				System.out.println("Enter the Eployee Name : ");
				String name = sc.nextLine();
				System.out.println("Enter the Eployee Department : ");
				String dept = sc.nextLine();
				System.out.println("Enter the Eployee Salary : ");
				Double sal = Double.parseDouble(sc.nextLine());
				System.out.println("Enter the Eployee destination : ");
				String desti = sc.nextLine();
				LocalDate lDate = LocalDate.of(2013, 3, 10);
				Employee emp = new Employee(name, dept, sal, desti, lDate);
				
				control.addEmployee(emp);

			}
				break;
			case 2: {
				System.out.println("How many record you want to insert : ");
				int record = Integer.parseInt(sc.nextLine());
				List<Employee> empList = new ArrayList<Employee>();
				for(int i  =1 ; i<=record; i++) {
					System.out.println("Enter the Eployee Name : ");
					String name = sc.nextLine();
					System.out.println("Enter the Eployee Department : ");
					String dept = sc.nextLine();
					System.out.println("Enter the Eployee Salary : ");
					Double sal = Double.parseDouble(sc.nextLine());
					System.out.println("Enter the Eployee destination : ");
					String desti = sc.nextLine();
					LocalDate lDate = LocalDate.of(2013, 3, 10);
					Employee emp = new Employee(name, dept, sal, desti, lDate);
					empList.add(emp);
					
				}
				
				control.addMultipleEmployee(empList);
		
				

			}
				break;
			case 3: {
				System.out.println("Enter The id : ");
				Long id = Long.parseLong(sc.nextLine());
				
				control.findEmployeeById(id);
			}
				break;
			case 4: {
				control.getAllEmployee();

			}
				break;
			case 5: {
				System.out.println("Enter The id : ");
				Long id = Long.parseLong(sc.nextLine());
				control.deleteEmployeeById(id);
				

			}
				break;
			case 6: {
				
				control.deleteAllEmploye();

			}
				break;
			case 7: {
				control.countEmployee();
			}
				break;
			case 8: {
				System.out.println("Enter The id : ");
				Long id = Long.parseLong(sc.nextLine());
				
				control.checkEmployExistence(id);

			}
				break;
				
			case 9: {
				
				System.out.println("Enter the Column Name [eg.salary] ");
				String cName = sc.nextLine();
				System.out.println("Enter true for Asc And Enter flase for desc Order");
				boolean flag = sc.nextBoolean();
				
				control.sortEmployeeBySalary(null, cName);

			}
				break;
			case 10: {
				System.out.println("Enter teh Page No : ");
				int pageNo = Integer.parseInt(sc.nextLine());
				
				System.out.println("Enter the Page Size : ");
				int pageSize = Integer.parseInt(sc.nextLine());
				
				System.out.println("Enter the Column Name [eg. name] ");
				String cName = sc.nextLine();
				System.out.println("Enter true for Asc And Enter flase for desc Order");
				boolean flag = sc.nextBoolean();
				
				control.sortEmployeeByName(pageNo, pageSize, flag, cName);
				

			}
				break;
			case 11: {
				System.out.println("Enter the Page Size : ");
				int pageSize = Integer.parseInt(sc.nextLine());
				control.FetchAllEmployee(pageSize);;
				

			}
				break;
			case 12: {
				System.out.println("Thank you For Visiting our Applciation  : ");

			}
				break;
			 

			default:
				System.out.println("you Enter Wrong Choice ");
			}

		} while (choice != 13);
		
		sc.close();

	}

}
