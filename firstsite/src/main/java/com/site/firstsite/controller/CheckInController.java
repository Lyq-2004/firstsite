package com.site.firstsite.controller;

import com.site.firstsite.dto.ApiResponse;
import com.site.firstsite.entity.CheckIn;
import com.site.firstsite.entity.User;
import com.site.firstsite.repository.UserRepository;
import com.site.firstsite.service.CheckInService;
import com.site.firstsite.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/checkin")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CheckInController {
    
    private final CheckInService checkInService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @PostMapping
    public ApiResponse<CheckIn> checkIn(@RequestHeader("Authorization") String authHeader,
                                       @RequestParam(required = false) String remark,
                                       @RequestParam(required = false) String pictureUrl) {
        try {
            Long userId = extractUserIdFromToken(authHeader);
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            CheckIn checkIn = checkInService.checkIn(user, remark, pictureUrl);
            return ApiResponse.success("打卡成功", checkIn);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping("/today")
    public ApiResponse<Map<String, Object>> checkTodayStatus(@RequestHeader("Authorization") String authHeader) {
        try {
            Long userId = extractUserIdFromToken(authHeader);
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            boolean hasCheckedIn = checkInService.hasCheckedInToday(user);
            Map<String, Object> result = new HashMap<>();
            result.put("hasCheckedIn", hasCheckedIn);
            result.put("checkDate", LocalDate.now());
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping("/list")
    public ApiResponse<List<CheckIn>> getCheckInList(@RequestHeader("Authorization") String authHeader,
                                                     @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                     @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        try {
            Long userId = extractUserIdFromToken(authHeader);
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("用户不存在"));
            
            List<CheckIn> checkIns;
            if (startDate != null && endDate != null) {
                checkIns = checkInService.getUserCheckInsByDateRange(user, startDate, endDate);
            } else {
                checkIns = checkInService.getUserCheckIns(user);
            }
            return ApiResponse.success(checkIns);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    private Long extractUserIdFromToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("未授权访问");
        }
        String token = authHeader.substring(7);
        try {
            Long userId = jwtUtil.extractUserId(token);
            String username = jwtUtil.extractUsername(token);
            if (!jwtUtil.validateToken(token, username)) {
                throw new RuntimeException("Token已过期或无效");
            }
            return userId;
        } catch (Exception e) {
            throw new RuntimeException("Token验证失败: " + e.getMessage());
        }
    }
}

