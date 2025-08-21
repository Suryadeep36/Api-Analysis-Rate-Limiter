package org.example.apianalysis.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/hi")
    public String hi() {
        return "Hi";
    }

    @GetMapping("/hello/{name}")
    public String greetingByName(@PathVariable String name) {
        return "Hello " + name;
    }
}
