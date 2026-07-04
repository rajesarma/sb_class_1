package com.krishna.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class EmployeeDto {
  private int id;
  private String empName;
  private int age;

  /*@Override
  public String toString() {
    return "Employee{" +
        "id=" + id +
        ", name='" + empName + '\'' +
        ", age=" + age +
        '}';
  }*/
}
