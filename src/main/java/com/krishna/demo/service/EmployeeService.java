package com.krishna.demo.service;

import com.krishna.demo.model.Employee;
import java.util.List;

public interface EmployeeService {

  void addEmployee(Employee employee);

  List<Employee> findAll();
  Employee findById(Long id);
  Employee findByName(String name);


}
