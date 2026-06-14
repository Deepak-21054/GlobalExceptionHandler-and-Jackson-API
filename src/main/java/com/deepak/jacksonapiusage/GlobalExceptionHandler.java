package com.deepak.jacksonapiusage;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String dataNotFound(RuntimeException ex){
        return ex.getMessage();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String ,Object>> someArgument(IllegalArgumentException ex){
        Map<String,Object> obj = new HashMap<>();
        obj.put("root","Internal memory error");
        obj.put("message",ex.getMessage());
        obj.put("cause",ex.getCause());
        obj.put("class",ex.getClass());
        return new ResponseEntity<>(obj, HttpStatus.BAD_REQUEST);
    }




}
