package com.krishna.demo.controller;


import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.dto.EmployeeResponse;
import com.krishna.demo.service.EmployeeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

    EmployeeResponse employeeResponse = EmployeeResponse.builder().build();

    try {
      employeeDto = employeeServiceImpl.findById(empId);
    } catch (Exception e) {
      log.error("Employee not found for employee id: {}", empId);
      employeeResponse.setError("Internal server error :: " + e.getMessage());
      return ResponseEntity.internalServerError().body(employeeResponse);
    }

    employeeResponse.setEmployees(List.of(employeeDto));
    employeeResponse.setMessage("Single employee details");
    return ResponseEntity.ok(employeeResponse);
  }

  @GetMapping("/{empId}")
  public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long empId) {

    EmployeeDto employeeDto = employeeServiceImpl.findById(empId);
    /*return EmployeeResponse.builder()
        .employee(employeeDto)
        .build();*/

    EmployeeResponse employeeResponse = EmployeeResponse.builder()
        .employees(List.of(employeeDto))
        .message("Single employee details")
        .build();

    return ResponseEntity.ok(employeeResponse);

  }

  @GetMapping("/{empId}/accounts")
  public EmployeeDto getEmployeeAccounts(@PathVariable Long empId) {
    log.info("Employee accounts for employee id: {}", empId);
    return new EmployeeDto();
  }

  @PostMapping()
  public EmployeeDto createEmployee(@RequestBody EmployeeDto employeeDto) {
    return employeeServiceImpl.saveEmployee(employeeDto);
  }

  @PutMapping()
  public EmployeeDto updateEmployeeById(@RequestParam("empId") Long empId,
      @RequestBody EmployeeDto employeeDto) {
   return employeeServiceImpl.updateEmployeeById(empId, employeeDto);
  }

  @DeleteMapping()
  public EmployeeDto deleteEmployeeById(@RequestParam("empId") Long empId) {
    return employeeServiceImpl.deleteEmployee(empId);
  }
}
