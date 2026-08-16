package com.krishna.demo.misc;

public class ConditionStartsWithAbcImpl implements NameCondition {

  @Override
  public boolean test(String name) {
    return name.startsWith("abc");
  }
}
