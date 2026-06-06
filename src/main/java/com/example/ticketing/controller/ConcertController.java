package com.example.ticketing.controller;

import com.example.ticketing.dto.ConcertRequestDto;
import com.example.ticketing.entity.Concert;
import com.example.ticketing.service.ConcertService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/concerts")
@RequiredArgsConstructor // final 필드에 대한 생성자를 자동으로 생성해주는 Lombok 어노테이션
public class ConcertController {
    private final ConcertService concertService;

    @PostMapping
    public Concert createConcert(@RequestBody ConcertRequestDto requestDto){
        //DTO를 엔티티로 변환하여 서비스 레이어로 전달
        Concert concert = new Concert(
                requestDto.getTitle(),
                requestDto.getTotalSeats(),
                requestDto.getPrice(),
                requestDto.getDate(),
                requestDto.getArtist()
        );

        return concertService.createConcert(concert);
    }
}
