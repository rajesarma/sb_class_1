package com.krishna.demo.receiver;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.krishna.demo.dto.EmployeeDto;
import com.krishna.demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmployeeRabbitMqReceiver {
  private final EmployeeService employeeServiceImpl;
  private final ObjectMapper objectMapper;

  @RabbitListener(queues = "${employee.rmq-details.queue-name}")
  public void consumeEmployee(Message message) {
    String messageBody = new String(message.getBody());
    log.info("message received :: {}", messageBody);

    EmployeeDto employeeDto;
    try {
      employeeDto = objectMapper.readValue(messageBody, EmployeeDto.class);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }

    employeeServiceImpl.saveEmployee(employeeDto);
  }

}
