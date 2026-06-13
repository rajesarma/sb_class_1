package com.krishna.demo.misc;

public class EmployeeImplementor {
//  private final Employee employee;
  private Employee employee;

//  public EmployeeImplementor(Employee employee) {
//    this.employee = employee;
//  }

  public void setEmployee(Employee employee) {
    this.employee = employee;
  }

  public String getEmployeeName() {
    return employee.getName();
  }
}
