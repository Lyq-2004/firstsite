package com.site.firstsite.service;

import com.site.firstsite.entity.CheckIn;
import com.site.firstsite.entity.User;
import com.site.firstsite.repository.CheckInRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CheckInService {
    
    private final CheckInRepository checkInRepository;

    @Transactional
    public CheckIn checkIn(User user, String remark) {
        LocalDate today = LocalDate.now();
        Optional<CheckIn> existingCheckIn = checkInRepository.findByUserAndCheckDate(user, today);
        
        if (existingCheckIn.isPresent()) {
            throw new RuntimeException("今日已打卡，请勿重复打卡");
        }
        
        CheckIn checkIn = new CheckIn();
        checkIn.setUser(user);
        checkIn.setCheckDate(today);
        checkIn.setRemark(remark);
        return checkInRepository.save(checkIn);
    }

    public boolean hasCheckedInToday(User user) {
        LocalDate today = LocalDate.now();
        return checkInRepository.findByUserAndCheckDate(user, today).isPresent();
    }

    public List<CheckIn> getUserCheckIns(User user) {
        return checkInRepository.findByUserOrderByCheckDateDesc(user);
    }

    public List<CheckIn> getUserCheckInsByDateRange(User user, LocalDate startDate, LocalDate endDate) {
        return checkInRepository.findByUserAndDateRange(user, startDate, endDate);
    }
}


