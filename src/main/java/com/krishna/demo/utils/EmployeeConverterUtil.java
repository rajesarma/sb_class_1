package com.krishna.demo.utils;

import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.model.Employee;

public class EmployeeConverterUtil {

  public static Employee convert(EmployeeDto employeeDto) {
    return Employee.builder()
//        .id(employeeDto.getId() == null ? 0 : employeeDto.getId())
        .name(employeeDto.getName())
        .age(employeeDto.getAge())
        .build();
  }

  public static EmployeeDto convert(Employee employee) {
    return EmployeeDto.builder()
        .id(employee.getId() == 0 ? null : employee.getId())
        .name(employee.getName())
        .age(employee.getAge() == 0 ? null : employee.getAge())
        .build();
  }

}
