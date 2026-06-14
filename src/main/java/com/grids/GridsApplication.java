package com.grids;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class GridsApplication {

    @RequestMapping("/")
    String home() {
        return "Greetings from Grids :-)";
    }

    public static void main(String[] args) {
        SpringApplication.run(GridsApplication.class, args);
    }

}
