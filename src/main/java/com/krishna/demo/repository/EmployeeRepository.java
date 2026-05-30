package com.krishna.demo.repository;

import com.krishna.demo.model.Employee;
import java.util.List;

public interface EmployeeRepository {

  List<Employee> findAll();
  Employee findById(Long id);
  Employee findByName(String name);

}
