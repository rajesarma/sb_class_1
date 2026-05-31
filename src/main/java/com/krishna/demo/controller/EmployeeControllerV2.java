package com.krishna.demo.controller;


import com.krishna.demo.model.Employee;
import com.krishna.demo.service.EmployeeServiceImpl;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2/employee")
public class EmployeeControllerV2 {

  private final EmployeeServiceImpl employeeService;

  public EmployeeControllerV2(EmployeeServiceImpl employeeService) {
    System.out.println("EmployeeController constructor called");
    this.employeeService = employeeService;
  }

  @GetMapping("/all")
  public String getAllEmployees() {
    return "All Employees";
  }

  @GetMapping("")
  public String getEmployeeById(@RequestParam("empId") Long empId) {
    System.out.println("Employee Id :" + empId);
    return "Single Employee";
  }

  @PostMapping("")
  public String createEmployee(@RequestBody Employee employee) {
    System.out.println(employee.toString());
    return "Created Employee";
  }

  @DeleteMapping("")
  public String deleteEmployee(@RequestBody Employee employee) {
    System.out.println(employee.toString());
    return "Created Employee";
  }



 /* public static void main(String[] args) {
    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    EmployeeServiceImpl employeeServiceImpl = new EmployeeServiceImpl(employeeRepository);
//    EmployeeController employeeController = new EmployeeController(employeeServiceImpl);

//    EmployeeServiceImpl employeeServiceImpl = new EmployeeServiceImpl();

    Employee empl = employeeServiceImpl.findById(2L);
    System.out.println(empl);
  }*/
  


}
