package com.krishna.demo.service;

import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepository;
import com.krishna.demo.utils.EmployeeConverterUtil;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.SerializationUtils;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

  private final EmployeeRepository employeeRepository;

  @Override
  public List<EmployeeDto> findAll() {
    List<Employee> employees = employeeRepository.findAll();
    List<EmployeeDto> employeeDtos =
        employees.stream()
            .filter(Objects::nonNull)
            .filter(emp -> (emp.getId() / 2 == 0))
            //        .map(emp -> EmployeeConverterUtil.convert(emp))
            .map(EmployeeConverterUtil::convert)
//            .collect(Collectors.toList());
            .toList();

//    toList returns UnmodifiableList / Immutable List
   /* if (Objects.isNull(employeeDtos)) {
      return List.of();
    }*/
    return employeeDtos;
  }

  @Override
  public Optional<EmployeeDto> getById(Long id) {
    log.info("Employee Id : {}", id);
    Employee employee = employeeRepository.findById(id);

    if (Objects.isNull(employee) || employee.getId() == 0) {
      return Optional.empty();
    }

    /*if (employee == null) {
      return Optional.empty();
    }*/
//    return Optional.of(EmployeeConverterUtil.convert(employee));
//    return Optional.ofNullable(EmployeeConverterUtil.convert(employee));

    EmployeeDto employeeDto = new EmployeeDto();
    BeanUtils.copyProperties(employee, employeeDto);
//    Employee employee1 = SerializationUtils.clone(employee);

    // TODO Mapstruct
    // TODO ModelMapper
    return Optional.of(employeeDto);
  }

  @Override
  public EmployeeDto findByIdV2(Long id) {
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
//    Employee employee = EmployeeConverterUtil.convert(employeeDto);

    Employee employee = new Employee();
    BeanUtils.copyProperties(employeeDto, employee);

    Employee savedEmployee = employeeRepository.saveEmployee(employee);

    EmployeeDto savedEmployeeDto = new EmployeeDto();
    BeanUtils.copyProperties(savedEmployee, savedEmployeeDto);

//    return EmployeeConverterUtil.convert(savedEmployee);
    return savedEmployeeDto;
  }

  @Override
  public EmployeeDto updateEmployeeById(Long empId, EmployeeDto employeeDto) {
    log.info("Update employee for Id : {}", empId);
    log.info("Employee Data for update: {}", employeeDto);
    if (!employeeDto.getId().equals(empId)) {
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
