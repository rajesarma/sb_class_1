package com.krishna.demo.service;

import com.krishna.demo.model.Employee;
import java.util.List;

public interface EmployeeService {

  Employee saveEmployee(Employee employee);

  List<Employee> findAll();
  Employee findById(Long id);
  Employee findByIdV2(Long id);
  Employee findByName(String name);
  Employee updateEmployeeById(Long id, Employee employee);
  Employee deleteEmployee(Long id);


}
