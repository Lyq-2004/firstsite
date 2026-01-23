package com.site.firstsite.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "check_ins")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckIn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "check_date", nullable = false)
    private LocalDate checkDate;

    @Column(name = "check_time")
    private LocalDateTime checkTime;

    @Column(length = 500)
    private String remark;

    @Column(name = "picture_url", length = 1000)
    private String pictureUrl;

    @PrePersist
    protected void onCreate() {
        checkTime = LocalDateTime.now();
        if (checkDate == null) {
            checkDate = LocalDate.now();
        }
    }
}



