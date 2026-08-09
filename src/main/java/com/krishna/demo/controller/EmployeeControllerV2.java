package com.krishna.demo.controller;


import com.krishna.demo.model.Employee;
import com.krishna.demo.service.EmployeeService;
import com.krishna.demo.service.EmployeeServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v2/employee")
public class EmployeeControllerV2 {

  private final EmployeeService employeeService;

  public EmployeeControllerV2(EmployeeService employeeService) {
    log.info("EmployeeController constructor called");
    this.employeeService = employeeService;
  }

  @GetMapping("/all")
  public String getAllEmployees() {
    return "All Employees";
  }

  @GetMapping("")
  public String getEmployeeById(@RequestParam("empId") Long empId) {
    log.info("Employee Id : {}", empId);
    return "Single Employee";
  }

  @PostMapping("")
  public String createEmployee(@RequestBody Employee employee) {
    log.info(employee.toString());
    return "Created Employee";
  }

  @DeleteMapping("")
  public String deleteEmployee(@RequestBody Employee employee) {
    log.info(employee.toString());
    return "Created Employee";
  }
}
