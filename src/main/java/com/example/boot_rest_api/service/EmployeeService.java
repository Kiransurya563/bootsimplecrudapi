package com.example.boot_rest_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.boot_rest_api.dao.EmployeeDao;
import com.example.boot_rest_api.dto.Employee;

@Service
public class EmployeeService {

	@Autowired
	EmployeeDao employeeDao;

	public String insertEmployee(Employee employee) {
		return employeeDao.insertEmployee(employee);
	}

	public Employee fetchById(int pk) {
		Optional<Employee> e = employeeDao.fetchById(pk);
		if (e.isPresent()) {
			return e.get();
		} else
			return null;
	}

	public Object fetchAll() {
		List<Employee> list = employeeDao.fetchAll();
		if (list.isEmpty()) {
			return "no data found";
		}
		return list;
	}

	public String deleteById(int pk) {
		Optional<Employee> e = employeeDao.fetchById(pk);
		if (e.isPresent()) {
			employeeDao.deleteById(pk);
			return "data deleted";
		}
		return "no data found";
	}

	public String deleteAll() {
		List<Employee> list = employeeDao.fetchAll();
		if (list.isEmpty()) {
			return "no data found";
		}
		employeeDao.deleteAll();
		return "data deleted";
	}

	public String update(Employee employee) {
		employeeDao.update(employee);
		return "data updated";
	}

	public void insertEmployees(List<Employee> list) {
		employeeDao.insertEmployees(list);
	}

	public List<Employee> fetchByName(String name) {
		return employeeDao.fetchByName(name);
	}
}
