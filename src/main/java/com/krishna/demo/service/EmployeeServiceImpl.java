package com.krishna.demo.service;

import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepositoryImpl;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

  private final EmployeeRepositoryImpl employeeRepository;

  public EmployeeServiceImpl(EmployeeRepositoryImpl employeeRepository) {
    System.out.println("EmployeeServiceImpl constructor called");
    this.employeeRepository = employeeRepository;
  }

  @Override
  public List<Employee> findAll() {
    return List.of();
  }

  @Override
  public Employee findById(Long id) {
//    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    return employeeRepository.findById(id);
  }

  @Override
  public Employee findByName(String name) {
    return null;
  }

  @Override
  public void addEmployee(Employee employee) {

  }
}
