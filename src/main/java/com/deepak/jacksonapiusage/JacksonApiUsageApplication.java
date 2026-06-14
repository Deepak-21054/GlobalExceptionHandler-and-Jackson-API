package com.deepak.jacksonapiusage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;

@SpringBootApplication
public class JacksonApiUsageApplication {

    public static void main(String[] args) {
        SpringApplication.run(JacksonApiUsageApplication.class, args);

        //Object to JSON Conversion that internally uses setter Methods
//        ObjectMapper objectMapper = new ObjectMapper();
//        String s = objectMapper.writeValueAsString(new Employee(1,"deepak","cse",123.23f));
//        System.out.println(s);
////      JSON to object Conversion
//        ObjectMapper jsonToObject = new ObjectMapper();
//        Employee employee = jsonToObject.readValue(new File("C:\\Users\\mrrev\\IdeaProjects\\JacksonAPIUsage\\src\\main\\resources\\employee.json"), Employee.class);
//        System.out.println(employee);
    }

}
