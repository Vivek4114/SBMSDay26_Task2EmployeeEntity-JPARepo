package com.nit.main.entity;

import java.time.LocalDate;


import org.jspecify.annotations.NonNull;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Table(name = "Employee_101")
public class Employee {

	@Id
	@GeneratedValue(strategy =  GenerationType.AUTO)
	Long id;

	@NonNull
	String name;
	@NonNull
	String department;
	@NonNull
	Double salary;
	@NonNull
	String designation;
	@NonNull
	LocalDate joiningDate;

}
