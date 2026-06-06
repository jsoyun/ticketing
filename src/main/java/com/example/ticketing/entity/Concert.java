package com.example.ticketing.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA를 위한 기본 생성자 (보안상 protected)
public class Concert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int totalSeats;
    private int availableSeats;
    private int price;
    private LocalDateTime date;
    private String artist;

    public Concert(String title, int totalSeats, int price, LocalDateTime date, String artist) {
        this.title = title;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats; // 초기에는 모든 좌석이 사용 가능
        this.price = price;
        this.date = date;
        this.artist = artist;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}
