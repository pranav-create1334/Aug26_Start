package com.example.demo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class MyController
{

    private final MyService myService;

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        log.info("Received request GET /add a={} b={}", a, b);
        int result = myService.add(a, b);
        log.info("Responding with result={}", result);
        return result;
    }
}
