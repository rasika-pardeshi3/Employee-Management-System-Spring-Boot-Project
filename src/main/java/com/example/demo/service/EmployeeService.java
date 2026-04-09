package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.PreparedStatementSetter;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service("empService")
public class EmployeeService {
	@Autowired
	private EmployeeRepository empRepo;

	public boolean isAddNewEmployee(Employee employee) {
		return empRepo.isAddNewEmployee(employee);
	}

	public List<Employee> getAllEmoloyees() {
		return empRepo.getAllEmoloyees();
	}

	public Employee getEmployeeById(int id) {

		return empRepo.getEmployeeById(id);
	}

	public boolean isEmployeeById(int empid) {
		return empRepo.isDeleteById(empid);
	}

	public boolean isUpdate(Employee employee) {
		return empRepo.isUpdate(employee);
	}

	public List<Employee> getAllEmployeeBySerach(String pattern) {
		return empRepo.getEmployeeByPattern(pattern);
	}
}
