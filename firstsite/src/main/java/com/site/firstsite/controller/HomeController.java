package com.site.firstsite.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "每日打卡系统 API 服务");
        response.put("version", "1.0.0");
        response.put("status", "运行中");
        response.put("endpoints", Map.of(
            "注册", "POST /api/auth/register",
            "登录", "POST /api/auth/login",
            "打卡", "POST /api/checkin",
            "今日状态", "GET /api/checkin/today",
            "打卡历史", "GET /api/checkin/list"
        ));
        response.put("note", "请访问前端地址 http://localhost:3000 使用完整功能");
        return response;
    }
}



