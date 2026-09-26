package com.krishna.demo.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/rabbit")
@RequiredArgsConstructor
public class TestEmployeeRabbitMqController {
  private final RabbitTemplate rabbitTemplate;

  @Value("${employee.rmq-details.exchange}")
  private String exchange;

  @Value("${employee.rmq-details.routing-key}")
  private String routingKey;

  @PostMapping("/send")
  public ResponseEntity<String> sendMessage(@RequestBody String payload){
    rabbitTemplate.convertAndSend(exchange, routingKey, payload);
    return ResponseEntity.ok("Message sent");
  }
}
