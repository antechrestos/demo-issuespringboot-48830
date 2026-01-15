package org.demo.springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/helllo{name}")
    public String someBeanEnum(@PathVariable("name") String name) {
        return "Hello %s".formatted(name);
    }
}
