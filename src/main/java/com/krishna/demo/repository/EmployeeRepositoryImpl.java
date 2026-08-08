package com.krishna.demo.repository;

import com.krishna.demo.model.Employee;
import java.util.List;
import org.springframework.stereotype.Repository;

//@Repository
//public class EmployeeRepositoryImpl implements EmployeeRepository {
public class EmployeeRepositoryImpl {

//  @Override
  public List<Employee> findAll1() {
    Employee employee1 = new Employee();
    employee1.setId(1L);
    employee1.setName("Krishna1");
    employee1.setAge(30);

    Employee employee2 = new Employee();
    employee2.setId(2L);
    employee2.setName("Krishna2");
    employee2.setAge(35);

    Employee employee3 = new Employee();
    employee2.setId(3L);
    employee2.setName("Krishna3");
    employee2.setAge(36);

    Employee employee4 = new Employee();
    employee2.setId(4L);
    employee2.setName("Krishna4");
    employee2.setAge(36);

    return List.of(employee1, employee2, employee3, employee4);
  }

//  @Override
  public Employee findById1(Long id) {
    Employee employee = new Employee();
    employee.setId(1L);
    employee.setName("Krishna");
    employee.setAge(30);
    if (id == 1 && employee.getId().equals(id)) {
      return employee;
    }
    return new Employee();
  }

//  @Override
  public Employee findByName1(String name) {
    return null;
  }

//  @Override
  public Employee saveEmployee1(Employee employee) {
    if (employee.getId() == 0) {
      throw new RuntimeException("Employee not saved");
    }
    return employee;
  }

//  @Override
  public Employee updateEmployeeById1(Long id, Employee employee) {
    if (id == 1 && employee.getId().equals(id)) {
      return employee;
    }
    return null;
  }

//  @Override
  public Employee deleteEmployee1(Long id) {
    return null;
  }
}
