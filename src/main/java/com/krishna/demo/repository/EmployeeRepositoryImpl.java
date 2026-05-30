package com.krishna.demo.repository;

import com.krishna.demo.model.Employee;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

  public EmployeeRepositoryImpl() {
    System.out.println("EmployeeRepositoryImpl constructor called");
  }

  @Override
  public List<Employee> findAll() {
    return List.of();
  }

  @Override
  public Employee findById(Long id) {
    Employee employee = new Employee();
    employee.setId(1);
    employee.setName("Krishna");
    employee.setAge(30);
    if (id == 1 && employee.getId() == id) {
      return employee;
    }
    return null;
  }

  @Override
  public Employee findByName(String name) {
    return null;
  }
}
