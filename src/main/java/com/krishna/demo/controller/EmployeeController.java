package com.krishna.demo.controller;


import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.dto.EmployeeResponse;
import com.krishna.demo.exception.InvalidDataException;
import com.krishna.demo.service.EmployeeService;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
  private final EmployeeService employeeServiceImpl;

  @GetMapping("/all")
  public ResponseEntity<EmployeeResponse> getAllEmployees() {
    List<EmployeeDto> employeeDtoList = employeeServiceImpl.findAll();

    EmployeeResponse employeeResponse = EmployeeResponse.builder()
        .employees(employeeDtoList)
        .recordLength(employeeDtoList.size())
        .message("Multiple employee details")
        .build();

    return ResponseEntity.ok(employeeResponse);
  }

  @GetMapping()
//  public ResponseEntity<EmployeeResponse> getEmployeeByIdParams(@RequestParam Long empId) {
  public ResponseEntity<EmployeeResponse> getEmployeeByIdParams(@RequestParam(required = false) Long empId) {
//  public ResponseEntity<EmployeeResponse> getEmployeeByIdParams(@RequestParam(required = false, defaultValue = "1") Long empId) {
    log.info("Employee details for employee id: {}", empId);
    EmployeeDto employeeDto;

    Optional<EmployeeDto> employeeDtoOptional;
    EmployeeResponse employeeResponse = EmployeeResponse.builder().build();

    try {
      employeeDtoOptional = employeeServiceImpl.getById(empId);
    } catch (Exception e) {
      log.error("Employee not found for employee id: {}", empId);
      employeeResponse.setError("Internal server error :: " + e.getMessage());
      return ResponseEntity.internalServerError().body(employeeResponse);
    }

    if (employeeDtoOptional.isEmpty()) {
      return ResponseEntity.noContent().build();
    }

    employeeResponse.setEmployees(List.of(employeeDtoOptional.get()));
    employeeResponse.setRecordLength(1);
    employeeResponse.setMessage("Single employee details");
    return ResponseEntity.ok(employeeResponse);
  }

  @GetMapping("/{empId}")
  public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long empId) {

    Optional<EmployeeDto> employeeDtoOptional;
    EmployeeResponse employeeResponse = EmployeeResponse.builder().build();
    try {
      employeeDtoOptional = employeeServiceImpl.getById(empId);
    } catch (Exception e) {
      log.error("Employee not found for employee id: {}", empId);
      employeeResponse.setError("Internal server error :: " + e.getMessage());
      return ResponseEntity.internalServerError().body(employeeResponse);
    }

//    no employee found -> 204
    if (employeeDtoOptional.isEmpty()) {
      var headers = new HttpHeaders();
      headers.add("message", "No Data Found");
      return new ResponseEntity<>(employeeResponse, headers, HttpStatus.NO_CONTENT);
//      return ResponseEntity.noContent().build();
    }

    employeeResponse.setEmployees(List.of(employeeDtoOptional.get()));
    employeeResponse.setRecordLength(1);
    employeeResponse.setMessage("Single employee details");
    return ResponseEntity.ok(employeeResponse);
  }

  @GetMapping("/{empId}/accounts")
  public EmployeeDto getEmployeeAccounts(@PathVariable Long empId) {
    log.info("Employee accounts for employee id: {}", empId);
    return new EmployeeDto();
  }

  @PostMapping()
  public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody EmployeeDto employeeDto) {
    EmployeeResponse employeeResponse = EmployeeResponse.builder().build();
    try {
      employeeDto = employeeServiceImpl.saveEmployee(employeeDto);
    } catch (InvalidDataException e) {
      log.error("Employee not saved");
      employeeResponse.setError("Because of bad data, Employee not saved :: " + e.getMessage());
      return ResponseEntity.badRequest().body(employeeResponse);
    } catch (Exception e) {
      log.error("Employee not saved");
      employeeResponse.setError("Internal server error :: " + e.getMessage());
      return ResponseEntity.internalServerError().body(employeeResponse);
    }

    employeeResponse.setEmployees(List.of(employeeDto));
    employeeResponse.setMessage("Employee saved successfully");

    return new ResponseEntity<>(employeeResponse, HttpStatus.CREATED);
  }

  @PutMapping()
  public ResponseEntity<EmployeeResponse> updateEmployeeById(@RequestParam("empId") Long empId,
      @RequestBody EmployeeDto employeeDto) {
    EmployeeResponse employeeResponse = EmployeeResponse.builder().build();
    Optional<EmployeeDto> employeeDtoOptional;
    try {
      employeeDtoOptional = employeeServiceImpl.updateEmployeeById(empId, employeeDto);
    } catch (InvalidDataException e) {
      log.error("Employee not saved");
      employeeResponse.setError("Because of bad data, Employee not saved :: " + e.getMessage());
      return ResponseEntity.badRequest().body(employeeResponse);
    } catch (Exception e) {
      log.error("Employee not saved");
      employeeResponse.setError("Internal server error :: " + e.getMessage());
      return ResponseEntity.internalServerError().body(employeeResponse);
    }

    //    no employee found -> 204
    if (employeeDtoOptional.isEmpty()) {
      var headers = new HttpHeaders();
      headers.add("message", "No Data Found");
      return new ResponseEntity<>(employeeResponse, headers, HttpStatus.NO_CONTENT);
    }

    employeeResponse.setEmployees(List.of(employeeDtoOptional.get()));
    employeeResponse.setRecordLength(1);
    employeeResponse.setMessage("Updated employee details");
    return ResponseEntity.ok(employeeResponse);
  }

  @DeleteMapping()
  public ResponseEntity<EmployeeResponse> deleteEmployeeById(@RequestParam("empId") Long empId) {
    EmployeeResponse employeeResponse = EmployeeResponse.builder().build();
    Optional<EmployeeDto> employeeDtoOptional;
    try {
      employeeDtoOptional = employeeServiceImpl.deleteEmployee(empId);
    } catch (InvalidDataException e) {
      log.error("Employee not deleted");
      employeeResponse.setError("Because of bad data, Employee not deleted :: " + e.getMessage());
      return ResponseEntity.badRequest().body(employeeResponse);
    } catch (RuntimeException e) {
      log.error("Employee not saved");
      employeeResponse.setError("Internal server error :: " + e.getMessage());
      return ResponseEntity.internalServerError().body(employeeResponse);
    }

    if (employeeDtoOptional.isEmpty()) {
      var headers = new HttpHeaders();
      headers.add("message", "Employee Deleted");
      return new ResponseEntity<>(employeeResponse, headers, HttpStatus.NO_CONTENT);
    }
    employeeResponse.setMessage("Deleted employee details");
    return ResponseEntity.ok(employeeResponse);
  }
}
