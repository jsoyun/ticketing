package com.example.ticketing.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED) // JPA를 위한 기본 생성자 (보안상 protected)
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long concertId;
    private String userId; // 지금은 간단하게 ID만 문자열로 받읍시다.
    private LocalDateTime reservedAt;

    public Ticket(Long concertId, String userId) {
        this.concertId = concertId;
        this.userId = userId;
        this.reservedAt = LocalDateTime.now(); // 예약 시점 기록
    }

}
