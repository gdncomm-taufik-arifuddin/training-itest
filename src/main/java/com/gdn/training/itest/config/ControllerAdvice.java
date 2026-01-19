package com.gdn.training.itest.config;

import com.gdn.training.itest.exception.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvice {

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity onNotFoundException(){
    return ResponseEntity.notFound().build();
  }

}
