package com.krishna.demo.utils;

import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.model.Employee;

public class EmployeeConverterUtil {

  public static Employee convert(EmployeeDto employeeDto) {
    /*Employee employee = new Employee();
    employee.setId(employeeDto.getId());
    employee.setName(employeeDto.getEmpName());
    employee.setAge(employeeDto.getAge());
    return employee;*/

    Employee employee = Employee.builder()
        .id(employeeDto.getId())
        .name(employeeDto.getEmpName())
        .age(employeeDto.getAge())
        .build();

    return employee;
  }

  public static EmployeeDto convert(Employee employee) {
    /*EmployeeDto employeeDto = new EmployeeDto();
    employeeDto.setId(employee.getId());
    employeeDto.setEmpName(employee.getName());
    employeeDto.setAge(employee.getAge());
    return employeeDto;*/

    EmployeeDto employeeDto = EmployeeDto.builder()
        .id(employee.getId())
        .empName(employee.getName())
        .age(employee.getAge())
        .build();

    return employeeDto;
  }

}
