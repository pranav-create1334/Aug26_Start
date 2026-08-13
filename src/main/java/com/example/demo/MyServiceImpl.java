package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MyServiceImpl implements MyService {

    private static final Logger logger = LoggerFactory.getLogger(MyServiceImpl.class);

    @Override
    public int add(int a, int b) {
        logger.info("MyService.add called with a={} b={}", a, b);
        int result = a + b;
        logger.info("MyService.add result={}", result);
        return result;
    }
}
