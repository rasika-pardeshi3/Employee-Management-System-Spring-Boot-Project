package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exception.EmployeeNotFoundException;
import com.example.demo.Exception.ErrorMessage;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@CrossOrigin("http://localhost:5173")
public class EmployeeController {

	@Autowired
	EmployeeService empService;

	@PostMapping("/createEmployee")
	public String createEmployee(@RequestBody Employee employee) {
		boolean b = empService.isAddNewEmployee(employee);
		if (b) {
			return "Employee Added";
		} else {
			return "Employee not Added";
		}
	}

	@GetMapping("/viewAllEmployee")
	public List<Employee> getAllEmoloyees() {
		List<Employee> list = empService.getAllEmoloyees();
		if (list.size() != 0) {
			return list;
		} else {
			throw new EmployeeNotFoundException("There is no data in database so please add some data for view");
		}

	}

	@GetMapping("/searchEmployeeById/{empid}")
	public Employee searchEmployeeById(@PathVariable("empid") Integer id) {
		Employee emp = empService.getEmployeeById(id);
		if (emp != null) {
			return emp;
		}

		else {
			throw new EmployeeNotFoundException("Employee not found using" + id);
		}

	}

	@GetMapping("/deleteById/{empid}")
	public String deleteEmployeeById(@PathVariable("empid") Integer empid) {
		boolean b = empService.isEmployeeById(empid);
		if (b) {
			return "Employee Deleted";
		} else {
			throw new EmployeeNotFoundException("Employee not found by using" + empid);
		}
	}

	@PutMapping("/updateemployee")
	public String updateEmployee(@RequestBody Employee employee) {
		boolean b = empService.isUpdate(employee);
		if (b) {
			return "Employee record updated with id " + employee;
		} else {
			throw new EmployeeNotFoundException("Employee Not found using id " + employee.getId());
		}
	}

	@GetMapping("/search/{pattern}")
	public List<Employee> getAllEmployeeBySerach(@PathVariable("pattern") String pattern) {
		List<Employee> list = empService.getAllEmployeeBySerach(pattern);
		if (list.size() != 0) {
			return list;
		} else {
			throw new EmployeeNotFoundException("Employee not found in database table");
		}
	}
}


