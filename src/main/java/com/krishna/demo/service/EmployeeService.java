package com.krishna.demo.service;

import com.krishna.demo.dto.EmployeeDto;
import java.util.List;

public interface EmployeeService {

  EmployeeDto saveEmployee(EmployeeDto employeeDto);

  List<EmployeeDto> findAll();
  EmployeeDto findById(Long id);
  EmployeeDto findByIdV2(Long id);
  EmployeeDto findByName(String name);
  EmployeeDto updateEmployeeById(Long id, EmployeeDto employeeDto);
  EmployeeDto deleteEmployee(Long id);


}
