package com.krishna.demo.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionalHandler {

  @ExceptionHandler({ RuntimeException.class})
  public ResponseEntity<String> handleRuntimeException(HttpServletRequest request,
      HttpServletResponse response, Exception ex) {
    return handleLogging(request, response, ex, "Error", HttpStatus.INTERNAL_SERVER_ERROR);

  }

  @ExceptionHandler({ IndexOutOfBoundsException.class})
  public ResponseEntity<String> handleRuntimeException1(HttpServletRequest request,
      HttpServletResponse response, Exception ex) {
    return handleLogging(request, response, ex, "Error", HttpStatus.INTERNAL_SERVER_ERROR);

  }

  private ResponseEntity<String> handleLogging(HttpServletRequest request,
      HttpServletResponse response, Exception ex, String errorMessage, HttpStatus httpStatus) {
    log.error(ex.getMessage());
    return new ResponseEntity<>(errorMessage, httpStatus);
  }
}
