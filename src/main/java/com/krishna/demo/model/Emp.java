package com.krishna.demo.model;

public class Emp {
  private int id;

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  @Override
  public String toString() {
    return "Emp{" +
        "id=" + id +
        '}';
  }
}
