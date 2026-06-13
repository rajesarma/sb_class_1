package com.krishna.demo.misc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class TestComponent1 {
//  private final TestComponent2 testComponent2;

//  @Lazy
//  @Autowired
//  private TestComponent2 testComponent2;

  /*@Lazy
  public TestComponent1(TestComponent2 testComponent2) {
    System.out.println("Test Component1 constructor called");
    this.testComponent2 = testComponent2;
  }*/

  private TestComponent2 testComponent2;

//  @Autowired
  public void setTestComponent2(TestComponent2 testComponent2) {
    System.out.println("Employee Setter called");
    this.testComponent2 = testComponent2;
  }

}
