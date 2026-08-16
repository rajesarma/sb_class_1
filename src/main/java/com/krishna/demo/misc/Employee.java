package com.krishna.demo.misc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
  private long id;
  private String name;
  private int age;
  private double salary;

  public static long da = 10;

  public static void setDa(long da) {
    Employee.da = da;
  }

  public double getSalary() {
    return salary;
  }

  public int getAge() {
    return age;
  }

  public long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setAge(int age) {
    if (age > 1) {
      System.out.println("Age should be greater than 1");
    } else {
      this.age = age;
    }
  }

  public void setId(long id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setSalary(double salary) {
    this.salary = salary;
  }
}
