package com.example.employee.exception;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalhandlerException {
    @ExceptionHandler(RequestNotFoundException.class)
    public ResponseEntity<HashMap<String,Object>> RequestNotFoundExceptionHandling(RequestNotFoundException exception){
        HashMap<String,Object> result = new HashMap<>();
        result.put("Error : ", exception.getMessage());
        result.put("Status Code", HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(result,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<HashMap<String,Object>> ExceptionHandling(Exception exception){
        HashMap<String,Object> result = new HashMap<>();
        result.put("Error : ", exception.getMessage());
        return new ResponseEntity<>(result,HttpStatus.NOT_FOUND);
    }
}
