package com.example.springredis.controller;

import com.example.springredis.service.RedisService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedisController {

    private final RedisService redisService;

    public RedisController(RedisService redisService) {
        this.redisService = redisService;
    }

    @GetMapping("/test-redis")
    public String testRedis() {
        redisService.saveValue("mykey", "Hello Redis!");
        return redisService.getValue("mykey");
    }

}
