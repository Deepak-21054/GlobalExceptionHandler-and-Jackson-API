package com.deepak.jacksonapiusage;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/something")
    public void someOpertion(){
        throw new RuntimeException("Good run time excep");
    }

    @GetMapping("/illegal")
    public void illegelArgunment(){
        throw new IllegalArgumentException("bad args");
    }
}
