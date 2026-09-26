package com.krishna.demo.config;

import com.krishna.demo.model.Employee;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DemoConfig {

  @Value("${emp.age:30}")
  private Integer age;

  /*@Bean
  public RabbitAdmin rabbitAdmin(ConnectionFactory rabbitConnectionFactory){
    return new RabbitAdmin(rabbitConnectionFactory);
  }*/

  @Bean
  public Employee employee100Bean() {
    Employee employee = new Employee();
    employee.setId(100L);
    employee.setName("Krishna100");
    employee.setAge(age);
    return employee;
  }

  /*

  @Bean
  public Employee employee50Bean() {
    Employee employee = new Employee();
    employee.setId(50L);
    employee.setName("Krishna50");
    employee.setAge(50);
    return employee;
  }*/
}
