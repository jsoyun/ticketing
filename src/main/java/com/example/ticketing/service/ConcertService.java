package com.example.ticketing.service;

import com.example.ticketing.entity.Concert;
import com.example.ticketing.repository.ConcertRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ConcertService {
    // 1. DB에 콘서트 정보 저장
    // 2. 동시에 Redis에 잔여 좌석 수 저장

    // DB와 Redis를 동시에 업데이트하는 로직을 구현해야 합니다.
    // 왜 final로 선언하는가? final로 선언된 필드는 한 번 초기화된 후에는 값을 변경할 수 없기 때문에, 의존성 주입을 통해 초기화된 후에는 해당 필드가 변경되지 않도록 보장할 수 있습니다.
    // 이는 코드의 안정성과 가독성을 높이는 데 도움이 됩니다.
    private final ConcertRepository concertRepository;
    private final StringRedisTemplate redisTemplate;

    // 생성자 주입을 통해 의존성 주입
    // 왜 생성자에 final로 선언된 필드를 초기화하는가? 생성자에 final로 선언된 필드를 초기화하는 것은 객체의 불변성을 보장하기 위해서입니다.
    // 생성자에서 한 번 초기화된 후에는 해당 필드의 값이 변경되지 않도록 보장할 수 있습니다.
    public ConcertService(ConcertRepository concertRepository, StringRedisTemplate redisTemplate) {
        this.concertRepository = concertRepository;
        this.redisTemplate = redisTemplate;
    }

    @Transactional
    public Concert createConcert(Concert concert){
        // DB에 콘서트 정보 저장
        Concert savedConcert = concertRepository.save(concert);
        System.out.println("Concert saved: " + savedConcert.getTitle() + ", Available Seats: " + savedConcert.getAvailableSeats());
//         // Redis에 잔여 좌석 수 저장 (key : concert:좌석 ID, Value : 잔여 좌석 수)
//        String redisKey = "concert:availableSeats" + savedConcert.getId() ;
//        redisTemplate.opsForValue().set(redisKey, String.valueOf(savedConcert.getAvailableSeats()));
        return savedConcert;

    }

    public Concert getConcert(Long concertId){
        return concertRepository.findById(concertId).orElseThrow(() -> new RuntimeException("Concert not found"));
    }
}
