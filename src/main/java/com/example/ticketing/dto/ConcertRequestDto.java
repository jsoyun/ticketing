package com.example.ticketing.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class ConcertRequestDto {
    private String title;
    private int totalSeats;
    private int price;
    private LocalDateTime date;
    private String artist;
}
