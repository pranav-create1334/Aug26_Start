package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MyServiceImpl implements MyService {

    @Override
    public int add(int a, int b) {
        log.info("MyService.add called with a={} b={}", a, b);
        int result = a + b;
        log.info("MyService.add result={}", result);
        return result;
    }
}
