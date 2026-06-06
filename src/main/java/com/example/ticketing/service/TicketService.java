package com.example.ticketing.service;

import com.example.ticketing.entity.Ticket;
import com.example.ticketing.repository.ConcertRepository;
import com.example.ticketing.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final ConcertRepository concertRepository;
    // 왜 StringRedisTemplate을 사용하는가? StringRedisTemplate은 Redis와의 상호작용을 간편하게 해주는 Spring Data Redis의 템플릿 클래스입니다. Redis는 키-값 저장소로, StringRedisTemplate은 문자열 데이터를 Redis에 저장하고 조회하는 데 최적화되어 있습니다. 이를 통해 잔여 좌석 수와 같은 간단한 데이터를 Redis에 효율적으로 저장하고 관리할 수 있습니다.
    private final StringRedisTemplate redisTemplate;

//    @Transactional
//    public String reserveTicket(Long concertId, String userId){
//        // Redis에서 잔여 좌석 수 조회
//        String redisKey = "concert:availableSeats" + concertId;
//        // 1. Redis에서 좌석 1개 감소 (이 작업은 원자적으로 수행됨)
//        Long remainingSeats = redisTemplate.opsForValue().decrement(redisKey);
//
//        // 2. 좌석 확인
//        if (remainingSeats < 0) {
//            // 좌석이 없는데 깎았다면 다시 복구해주고 매진 처리
//            redisTemplate.opsForValue().increment(redisKey);
//            return "매진되었습니다.";
//        }
//
//        // 3. 좌석이 있다면 DB에 예약 내역 저장
//        Ticket ticket = new Ticket(concertId, userId);
//        ticketRepository.save(ticket);
//
//        return "예약 성공! 남은 좌석: " + remainingSeats;
//
//    }
    @Transactional
    public String reserveTicket(Long concertId, String userId){

       //Redis 안쓰고 DB로 확인 좌석 예약
        System.out.println("Concert ID: " + concertId);
        System.out.println("User ID: " + userId);
        // 1. DB에서 예약된 좌석 수 조회
        // 실제 예약된 티켓 수
        int reservedTickets = ticketRepository.countByConcertId(concertId);
        int totalSeats = concertRepository.getById(concertId).getTotalSeats();


        System.out.println("reservedTickets: " + reservedTickets);
        System.out.println("totalSeats: " + totalSeats);
        // 2. 남은 좌석 수
        int remainingSeats = totalSeats - reservedTickets;
        System.out.println("remainingSeats: " + remainingSeats);

        if(remainingSeats <= 0) {
            return "매진되었습니다.";
        }


        // 좌석이 있다면 DB에 예약 내역 저장
        Ticket save = ticketRepository.save(new Ticket(concertId, userId));
        System.out.println("Ticket saved: " + save.getId() + ", Concert ID: " + save.getConcertId() + ", User ID: " + save.getUserId());

//        ticketRepository.findAll().forEach(ticket -> {
//            System.out.println("Existing Ticket - ID: " + ticket.getId() + ", Concert ID: " + ticket.getConcertId() + ", User ID: " + ticket.getUserId());
//        });


        //3. 좌석이 있다면 DB에 예약 내역 저장 후, 콘서트의 잔여 좌석 수 업데이트
        concertRepository.findById(concertId).ifPresent(concert -> {
            concert.setAvailableSeats(remainingSeats -1);
            // 조회한 실제 예약된 좌석들,,
            concertRepository.save(concert);
        });

        return "예약 성공! 남은 좌석: " + remainingSeats;

    }

    public int getReservedTickets(Long concertId){
        int reservedTickets = ticketRepository.countByConcertId(concertId);
        System.out.println("getReservedTickets - Concert ID: " + concertId + ", Reserved Tickets: " + reservedTickets);
        return reservedTickets;
    }
}
