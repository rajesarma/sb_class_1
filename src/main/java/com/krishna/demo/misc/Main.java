package com.krishna.demo.misc;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
//    System.out.printf("Hello and welcome!");

    /*for (int i = 1; i <= 5; i++) {
      //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
      // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
      System.out.println("i = " + i);
    }*/
//    System.out.println(args[0]);
//    Employee.da = 10;
    Employee e1 = new Employee();
    e1.setId(1);
    e1.setName("Lakshmi");

    Employee.setDa(20);

    System.out.println(e1.getId() + " " + e1.getName() + " " + e1.getAge() + " " + e1.getSalary() + " " + Employee.da);
    e1.setAge(2);

    Employee e2 = new Employee();
    e2.setId(2);
    e2.setName("Krishna");

    System.out.println(e2.getId() + " " + e2.getName() + " " + e2.getAge() + " " + e2.getSalary() + " " + Employee.da);

//    EmployeeImplementor employeeImplementor = new EmployeeImplementor(e1);
    EmployeeImplementor employeeImplementor = new EmployeeImplementor();
    employeeImplementor.setEmployee(e1);
    System.out.println("Employee Name :: " + employeeImplementor.getEmployeeName());
  }

}