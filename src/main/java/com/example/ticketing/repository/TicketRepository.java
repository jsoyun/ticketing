package com.example.ticketing.repository;

import com.example.ticketing.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    // 특정 콘서트에 대한 예약된 티켓 수를 조회하는 메서드
    int countByConcertId(Long concertId);
}
