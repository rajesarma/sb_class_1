package com.krishna.demo.repository;

import com.krishna.demo.model.Employee;
import java.util.List;

public interface EmployeeRepository {

  List<Employee> findAll();
  Employee findById(Long id);
  Employee findByName(String name);
  Employee saveEmployee(Employee employee);
  Employee updateEmployeeById(Long id, Employee employee);
  Employee deleteEmployee(Long id);

}
