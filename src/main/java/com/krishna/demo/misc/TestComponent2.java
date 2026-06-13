package com.krishna.demo.misc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class TestComponent2 {

//  @Lazy
//  @Autowired
//  private TestComponent1 testComponent1;

  /*private final TestComponent1 testComponent1;

  public TestComponent2(TestComponent1 testComponent1) {
    System.out.println("Test Component2 constructor called");
    this.testComponent1 = testComponent1;
  }*/

  private TestComponent1 testComponent1;

//  @Autowired
  public void setTestComponent2(TestComponent1 testComponent1) {
    System.out.println("Employee Setter called");
    this.testComponent1 = testComponent1;
  }

}
