package com.krishna.demo.service;

import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.exception.InvalidDataException;
import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepository;
import com.krishna.demo.utils.EmployeeConverterUtil;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@Profile("dev")
public class EmployeeServiceImpl implements EmployeeService {

  @Value("${db.record-length:5}")
  private Integer recordLength;

  private final EmployeeRepository employeeRepository;

  @Override
  public List<EmployeeDto> findAll() {
    List<Employee> employees = employeeRepository.findAll();
    List<EmployeeDto> employeeDtos =
        employees.stream()
            .filter(Objects::nonNull)
//            .filter(emp -> emp.getId() != null)
//            .filter(emp -> (emp.getId() / 2 == 0))
            //        .map(emp -> EmployeeConverterUtil.convert(emp))
            .map(EmployeeConverterUtil::convert)
//            .map(e -> EmployeeConverterUtil.convert(e))
//            .collect(Collectors.toList());
            .limit(recordLength)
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
    Optional<Employee> employeeOptional = employeeRepository.findById(id);

    if (employeeOptional.isEmpty()) {
      return Optional.empty();
    }

    Employee employee = employeeOptional.get();
    if (employee.getId() == 0) {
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
//    Employee employee = employeeRepository.findById(id);

    Optional<Employee> employeeOptional = employeeRepository.findById(id);

    if (employeeOptional.isEmpty()) {
      return null;
    }

    Employee employee = employeeOptional.get();
    if (employee.getId() == 0) {
      return null;
    }

    return EmployeeConverterUtil.convert(employee);
  }

  @Override
  public EmployeeDto findByName(String name) {
    return null;
  }

  // TODO Transactional
  @Override
  public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
    log.info("Employee Data : {}", employeeDto);
    Employee employee = EmployeeConverterUtil.convert(employeeDto);
//    BeanUtils.copyProperties(employeeDto, employee);
    Employee savedEmployee;
    try {
      savedEmployee = employeeRepository.save(employee);
    } catch (RuntimeException e) { //TODO Exception handling for SQL
      log.error("Employee not saved");
      throw new InvalidDataException(e.getMessage());
    }
    EmployeeDto savedEmployeeDto = new EmployeeDto();
    BeanUtils.copyProperties(savedEmployee, savedEmployeeDto);
    return savedEmployeeDto;
  }

  @Override
  public Optional<EmployeeDto> updateEmployeeById(Long empId, EmployeeDto employeeDto) {
    log.info("Update employee for Id : {}", empId);
    log.info("Employee Data for update: {}", employeeDto);

    if (!employeeDto.getId().equals(empId)) {
      log.info("Update employee not matched with employee data : {}", empId);
      return Optional.empty();
    }

//    Employee existingEmployee = employeeRepository.findById(empId);

    Optional<Employee> employeeOptional = employeeRepository.findById(empId);

    if (employeeOptional.isEmpty()) {
      return Optional.empty();
    }

    Employee existingEmployee = employeeOptional.get();
    if (existingEmployee.getId() == 0) {
      return Optional.empty();
    }

    BeanUtils.copyProperties(employeeDto, existingEmployee);
    Employee updatedEmployee = employeeRepository.save(existingEmployee);

    BeanUtils.copyProperties(updatedEmployee, employeeDto);
    return Optional.of(employeeDto);
  }

  @Override
  public Optional<EmployeeDto> deleteEmployee(Long empId) {
    log.info("Employee Id for deletion : {}", empId);

//    Employee existingEmployee = employeeRepository.findById(empId);

    Optional<Employee> employeeOptional = employeeRepository.findById(empId);

    if (employeeOptional.isEmpty()) {
      return Optional.empty();
    }

    Employee existingEmployee = employeeOptional.get();
    if (existingEmployee.getId() == 0) {
      return Optional.empty();
    }

    if (existingEmployee.getId() == 0) {
      throw new InvalidDataException("Employee not found for this ID");
    }
    try {
//      employeeRepository.deleteEmployee(empId);
      employeeRepository.deleteById(empId);
//      employeeRepository.delete(employeeOptional.get());
//      employeeRepository.delete(existingEmployee);
    } catch (RuntimeException e) { //TODO Exception handling for SQL
      log.error("Employee not Deleted");
      throw new RuntimeException(e.getMessage());
    }
    log.info("Employee Deleted for id :: {}", empId);
    return Optional.empty();
  }
}
