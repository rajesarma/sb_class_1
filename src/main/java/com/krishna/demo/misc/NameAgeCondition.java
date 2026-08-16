package com.krishna.demo.misc;

public interface NameAgeCondition {
  boolean test(String name, Integer age);

//  @Override
//  public boolean test(String name, int age) {
//    return name.startsWith("abc") && age > 30;
//  }
}
