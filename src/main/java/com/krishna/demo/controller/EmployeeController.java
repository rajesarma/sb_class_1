package com.krishna.demo.controller;


import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.service.EmployeeService;
import java.util.List;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class EmployeeController {

  //  @Autowired
  private final EmployeeService employeeServiceImpl;

  /*public EmployeeController(
//      @Qualifier("employeeJdbcServiceImpl")
      EmployeeService employeeService) {
    System.out.println("EmployeeController constructor called");
    this.employeeService = employeeService;
  }*/

  /*private EmployeeService employeeService;

  @Autowired
  public void setEmployeeService(EmployeeService employeeService) {
    System.out.println("Employee Setter called");
    this.employeeService = employeeService;
  }*/

  @GetMapping("/all")
  public List<EmployeeDto> getAllEmployees() {
    return employeeServiceImpl.findAll();
  }

  @GetMapping()
  public EmployeeDto getEmployeeById(@RequestParam("empId") Long empId) {
    return employeeServiceImpl.findById(empId);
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


 /* public static void main(String[] args) {
    EmployeeRepositoryImpl employeeRepository = new EmployeeRepositoryImpl();
    EmployeeServiceImpl employeeServiceImpl = new EmployeeServiceImpl(employeeRepository);
//    EmployeeController employeeController = new EmployeeController(employeeServiceImpl);

//    EmployeeServiceImpl employeeServiceImpl = new EmployeeServiceImpl();

    Employee empl = employeeServiceImpl.findById(2L);
    System.out.println(empl);
  }*/
  


}
