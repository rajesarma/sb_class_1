package com.krishna.demo.repository;

import com.krishna.demo.model.Employee;
import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

  private final Employee employee1;
  private final Employee employee2;

  public EmployeeRepositoryImpl(@Qualifier("employee50Bean")Employee employee1,
      @Qualifier("employee100Bean")Employee employee2
      ) {
    System.out.println("EmployeeRepositoryImpl constructor called");
    this.employee1 = employee1;
    this.employee2 = employee2;
    System.out.println("Employee1 name :: " + this.employee1.getName());
    System.out.println("Employee2 name :: " + this.employee2.getName());
  }

  @Override
  public List<Employee> findAll() {
    Employee employee1 = new Employee();
    employee1.setId(1);
    employee1.setName("Krishna1");
    employee1.setAge(30);
    Employee employee2 = new Employee();
    employee2.setId(2);
    employee2.setName("Krishna2");
    employee2.setAge(35);

    return List.of(employee1, employee2);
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
    return this.employee1;
  }

  @Override
  public Employee findByName(String name) {
    return null;
  }

  @Override
  public Employee saveEmployee(Employee employee) {
    return employee;
  }

  @Override
  public Employee updateEmployeeById(Long id, Employee employee) {
    return employee;
  }

  @Override
  public Employee deleteEmployee(Long id) {
    return null;
  }
}
