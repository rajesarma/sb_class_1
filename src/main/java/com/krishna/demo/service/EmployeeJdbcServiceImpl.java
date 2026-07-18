package com.krishna.demo.service;

import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepository;
import com.krishna.demo.utils.EmployeeConverterUtil;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeJdbcServiceImpl implements EmployeeService {

  private final EmployeeRepository employeeRepository;

  @Override
  public List<EmployeeDto> findAll() {
    List<Employee> employees = employeeRepository.findAll();
    return employees.stream()
        .map(EmployeeConverterUtil::convert)
        .toList();
  }

  @Override
  public Optional<EmployeeDto> getById(Long id) {
    log.info("Employee Id : {}", id);
    Employee employee = employeeRepository.findById(id);
//    return EmployeeConverterUtil.convert(employee);
    return Optional.ofNullable(EmployeeConverterUtil.convert(employee));
  }

  @Override
  public EmployeeDto findByIdV2(Long id) {
    log.info("Employee Id : {}", id);
    Employee employee = employeeRepository.findById(id);
    return EmployeeConverterUtil.convert(employee);
  }

  @Override
  public EmployeeDto findByName(String name) {
    return null;
  }

  @Override
  public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
    log.info("Employee Data : {}", employeeDto);
    Employee employee = EmployeeConverterUtil.convert(employeeDto);
    Employee savedEmployee = employeeRepository.saveEmployee(employee);
    return EmployeeConverterUtil.convert(savedEmployee);
  }

  @Override
  public EmployeeDto updateEmployeeById(Long empId, EmployeeDto employeeDto) {
    log.info("Update employee for Id : {}", empId);
    log.info("Employee Data for update: {}", employeeDto);
    if (employeeDto.getId() != empId) {
      log.info("Update employee not matched with employee data : {}", empId);
      return null;
    }
    Employee employee = EmployeeConverterUtil.convert(employeeDto);
    Employee updatedEmployee = employeeRepository.updateEmployeeById(empId, employee);
    return EmployeeConverterUtil.convert(updatedEmployee);
  }

  @Override
  public EmployeeDto deleteEmployee(Long id) {
    log.info("Employee Id for deletion : {}", id);
    Employee employee = employeeRepository.deleteEmployee(id);
    return EmployeeConverterUtil.convert(employee);
  }
}
