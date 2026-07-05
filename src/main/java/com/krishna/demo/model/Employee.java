package com.krishna.demo.model;

import java.io.Serial;
import java.io.Serializable;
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
public class Employee implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;
  private long id;
  private String name;
  private int age;
}
