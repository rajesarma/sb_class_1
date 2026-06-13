package com.krishna.demo.misc;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public abstract class TestImpl implements Test {

  List<String> l3;

  @Override
  public void test1() {

    List<String> l1 = new ArrayList<>();
    List<String> l2 = new LinkedList<>();

    l3.add("Krishna");

  }
}
