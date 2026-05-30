package com.krishna.demo.controller;


import com.krishna.demo.service.EmployeeServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Controller
@RequestMapping("/demo")
public class EmployeeController {

  private final EmployeeServiceImpl employeeService;

  public EmployeeController(EmployeeServiceImpl employeeService) {
    System.out.println("EmployeeController constructor called");
    this.employeeService = employeeService;
  }

 /* public static void main(String[] args) {
    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    EmployeeServiceImpl employeeServiceImpl = new EmployeeServiceImpl(employeeRepository);
//    EmployeeController employeeController = new EmployeeController(employeeServiceImpl);

//    EmployeeServiceImpl employeeServiceImpl = new EmployeeServiceImpl();

    Employee empl = employeeServiceImpl.findById(2L);
    System.out.println(empl);
  }*/
  
  @GetMapping("/test")
//  @ResponseBody
  public String testEndpoint() {
    return "Test Result";
  }

}
