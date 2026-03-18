package com.example.boot_rest_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.boot_rest_api.dao.EmployeeDao;
import com.example.boot_rest_api.dto.Employee;
import com.example.boot_rest_api.service.EmployeeService;

@RestController
//@Controller and @ResponseBody 
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;

	@PostMapping
	public String insertEmployee(@RequestBody Employee employee) {
		// System.out.println(employee);
		return employeeService.insertEmployee(employee);
	}

	@GetMapping("/id")
	public Employee fetchById(@RequestParam int pk) {
		// System.out.println(pk);
		return employeeService.fetchById(pk);
	}

	@GetMapping
	public Object fetchAll() {
		return employeeService.fetchAll();
	}

	// localhost:9000/api/employees/id (delete)
	@DeleteMapping("/id")
	public String deleteById(@RequestParam int pk) {
		return employeeService.deleteById(pk);
	}

	// localhost:9000/api/employees (delete)
	@DeleteMapping
	public String deleteAll() {
		return employeeService.deleteAll();
	
	}

	@PutMapping
	public String update(@RequestBody Employee employee) {
		return employeeService.update(employee);
	}

	@PostMapping("/all")
	public void insertEmployees(@RequestBody List<Employee> list) {
		employeeService.insertEmployees(list);
	}

	@GetMapping("/ename")
	public List<Employee> fetchByName(@RequestParam String name) {
		return employeeService.fetchByName(name);
	}
}
