package com.krishna.demo.controller;


import com.krishna.demo.model.Employee;
import com.krishna.demo.repository.EmployeeRepositoryImpl;
import com.krishna.demo.service.EmployeeService;
import com.krishna.demo.service.EmployeeServiceImpl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

  //  @Autowired
  private final EmployeeService employeeService;

  public EmployeeController(
//      @Qualifier("employeeJdbcServiceImpl")
      EmployeeService employeeService) {
    System.out.println("EmployeeController constructor called");
    this.employeeService = employeeService;
  }

  /*private EmployeeService employeeService;

  @Autowired
  public void setEmployeeService(EmployeeService employeeService) {
    System.out.println("Employee Setter called");
    this.employeeService = employeeService;
  }*/

  @GetMapping("/all")
  public List<Employee> getAllEmployees() {
    return employeeService.findAll();
  }

  @GetMapping()
  public Employee getEmployeeById(@RequestParam("empId") Long empId) {
    return employeeService.findById(empId);
  }

  @PostMapping()
  public Employee createEmployee(@RequestBody Employee employee) {
    return employeeService.saveEmployee(employee);
  }

  @PutMapping()
  public Employee updateEmployeeById(@RequestParam("empId") Long empId,
      @RequestBody Employee employee) {
   return employeeService.updateEmployeeById(empId, employee);
  }

  @DeleteMapping()
  public Employee deleteEmployeeById(@RequestParam("empId") Long empId) {
    return employeeService.deleteEmployee(empId);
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
