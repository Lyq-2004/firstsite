package com.site.firstsite.repository;

import com.site.firstsite.entity.CheckIn;
import com.site.firstsite.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

//访问层
@Repository
public interface CheckInRepository extends JpaRepository<CheckIn, Long> {
    Optional<CheckIn> findByUserAndCheckDate(User user, LocalDate checkDate);
    
    List<CheckIn> findByUserOrderByCheckDateDesc(User user);
    
    @Query("SELECT c FROM CheckIn c WHERE c.user = :user AND c.checkDate >= :startDate AND c.checkDate <= :endDate ORDER BY c.checkDate DESC")
    List<CheckIn> findByUserAndDateRange(@Param("user") User user, 
                                         @Param("startDate") LocalDate startDate, 
                                         @Param("endDate") LocalDate endDate);
}



