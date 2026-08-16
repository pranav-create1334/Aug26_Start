package com.example.demo;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MyServiceImpl implements MyService {

    @Value("${my.key:undefined}")
    private String myKey;

    @PostConstruct
    public void init() {
        log.info("Configured my.key = {}", myKey);
    }

    @Override
    public int add(int a, int b) {
        log.info("MyService.add called with a={} b={}", a, b);
        int result = a + b;
        log.info("MyService.add result={}", result);
        return result;
    }
}
