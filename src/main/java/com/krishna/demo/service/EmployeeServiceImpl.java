package com.krishna.demo.service;

import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepository;
import com.krishna.demo.utils.EmployeeConverterUtil;
import java.util.List;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
//@Primary
public class EmployeeServiceImpl implements EmployeeService {

//  @Autowired
  private final EmployeeRepository employeeRepository;

  public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
    System.out.println("EmployeeServiceImpl constructor called");
    this.employeeRepository = employeeRepository;
  }

  /*@Autowired
  public void setEmployeeRepository(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }*/

  @Override
  public List<EmployeeDto> findAll() {
    List<Employee> employees = employeeRepository.findAll();
    return employees.stream()
        .map(EmployeeConverterUtil::convert)
        .toList();
  }

  @Override
  public EmployeeDto findById(Long id) {
//    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    System.out.println("Employee Id :" + id);
    Employee employee = employeeRepository.findById(id);
    return EmployeeConverterUtil.convert(employee);
  }

  @Override
  public EmployeeDto findByIdV2(Long id) {
//    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    Employee employee = employeeRepository.findById(id);
    return EmployeeConverterUtil.convert(employee);
  }

  @Override
  public EmployeeDto findByName(String name) {
    return null;
  }

  @Override
  public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
    System.out.println(employeeDto.toString());
//    return employeeRepository.saveEmployee(employee);
    Employee employee = EmployeeConverterUtil.convert(employeeDto);
    Employee savedEmployee = employeeRepository.saveEmployee(employee);
    return EmployeeConverterUtil.convert(savedEmployee);
  }

  @Override
  public EmployeeDto updateEmployeeById(Long empId, EmployeeDto employeeDto) {
    System.out.println("Update employee for Id :" + empId);
    System.out.println(employeeDto.toString());
    if (employeeDto.getId() != empId) {
      System.out.println("Update employee not matched with employee data :" + empId);
      return null;
    }
    Employee employee = EmployeeConverterUtil.convert(employeeDto);
    Employee updatedEmployee = employeeRepository.updateEmployeeById(empId, employee);
    return EmployeeConverterUtil.convert(updatedEmployee);
  }

  @Override
  public EmployeeDto deleteEmployee(Long id) {
    System.out.println("Employee Id for deletion :" + id);

    Employee employee = employeeRepository.deleteEmployee(id);
    return EmployeeConverterUtil.convert(employee);
  }
}
