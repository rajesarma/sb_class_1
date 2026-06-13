package com.krishna.demo.service;

import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EmployeeJdbcServiceImpl implements EmployeeService {

//  @Autowired
  private final EmployeeRepository employeeRepository;

  public EmployeeJdbcServiceImpl(EmployeeRepository employeeRepository) {
    System.out.println("EmployeeServiceImpl constructor called");
    this.employeeRepository = employeeRepository;
  }

  /*@Autowired
  public void setEmployeeRepository(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }*/

  @Override
  public List<Employee> findAll() {
    return employeeRepository.findAll();
  }

  @Override
  public Employee findById(Long id) {
//    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    System.out.println("Employee Id :" + id);
    return employeeRepository.findById(id);
  }

  @Override
  public Employee findByIdV2(Long id) {
//    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    return employeeRepository.findById(id);
  }

  @Override
  public Employee findByName(String name) {
    return null;
  }

  @Override
  public Employee saveEmployee(Employee employee) {
    System.out.println(employee.toString());
    return employeeRepository.saveEmployee(employee);
  }

  @Override
  public Employee updateEmployeeById(Long empId, Employee employee) {
    System.out.println("Update employee for Id :" + empId);
    System.out.println(employee.toString());
    if (employee.getId() != empId) {
      System.out.println("Update employee not matched with employee data :" + empId);
      return null;
    }
    return employeeRepository.updateEmployeeById(empId, employee);
  }

  @Override
  public Employee deleteEmployee(Long id) {
    System.out.println("Employee Id for deletion :" + id);
    return employeeRepository.deleteEmployee(id);
  }
}
