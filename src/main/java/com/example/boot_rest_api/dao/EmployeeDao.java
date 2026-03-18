package com.example.boot_rest_api.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.boot_rest_api.dto.Employee;
import com.example.boot_rest_api.repository.EmployeeRepository;

@Repository
public class EmployeeDao {

	@Autowired
	EmployeeRepository employeeRepository;

	public String insertEmployee(Employee employee) {
		employeeRepository.save(employee);
		return "data inserted";
	}

	public Optional<Employee> fetchById(int pk) {
		return employeeRepository.findById(pk);

	}

	public List<Employee> fetchAll() {
		return employeeRepository.findAll();
	}

	public void deleteById(int pk) {
		employeeRepository.deleteById(pk);
	}

	public void deleteAll() {
		employeeRepository.deleteAll();
	}

	public void update(Employee employee) {
		employeeRepository.save(employee);
	}

	public void insertEmployees(List<Employee> list) {
		employeeRepository.saveAll(list);
	}

	public List<Employee> fetchByName(String name) {
		return employeeRepository.findAllByName(name);
	}
}
