package com.site.firstsite.controller;

import com.site.firstsite.dto.ApiResponse;
import com.site.firstsite.dto.LoginRequest;
import com.site.firstsite.dto.LoginResponse;
import com.site.firstsite.dto.RegisterRequest;
import com.site.firstsite.entity.User;
import com.site.firstsite.service.UserService;
import com.site.firstsite.util.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {
    
    private final UserService userService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ApiResponse<LoginResponse> register(@Valid @RequestBody RegisterRequest request) {
        try {
            User user = userService.register(request.getUsername(), request.getPassword(), request.getEmail());
            String token = jwtUtil.generateToken(user.getUsername(), user.getId());
            LoginResponse response = new LoginResponse(token, user.getUsername(), user.getId());
            return ApiResponse.success("注册成功", response);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            User user = userService.findByUsername(request.getUsername())
                    .orElseThrow(() -> new RuntimeException("用户名或密码错误"));
            
            if (!userService.validatePassword(request.getPassword(), user.getPassword())) {
                throw new RuntimeException("用户名或密码错误");
            }
            
            String token = jwtUtil.generateToken(user.getUsername(), user.getId());
            LoginResponse response = new LoginResponse(token, user.getUsername(), user.getId());
            return ApiResponse.success("登录成功", response);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}



