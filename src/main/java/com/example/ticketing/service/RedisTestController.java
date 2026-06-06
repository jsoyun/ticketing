package com.example.ticketing.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedisTestController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping("/redis-test")
    public String testRedis() {
        // Redis에 데이터 저장 - Key-Value' 형태로 저장
        redisTemplate.opsForValue().set("testKey", "Hello, Redis!");

        // Redis에서 데이터 조회
        String value = redisTemplate.opsForValue().get("testKey");

        return "Redis에서 가져온 값: " + value;
    }
}
