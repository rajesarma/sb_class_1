package com.krishna.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "employee")
public class Employee implements Serializable {

  @Id
//  @GeneratedValue(strategy = GenerationType.IDENTITY)

  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
  @SequenceGenerator(name = "emp_seq", sequenceName = "emp_sequence", allocationSize = 1)
  private Long id;
  @Serial
  private static final long serialVersionUID = 1L;

  @Column(name = "emp_name")
  private String name;
  @Column(name = "emp_age")
  private int age;
  @Column(name = "emp_salary")
  private Long salary;
}
