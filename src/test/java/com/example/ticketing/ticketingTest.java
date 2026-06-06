package com.example.ticketing;

import com.example.ticketing.entity.Concert;
import com.example.ticketing.service.ConcertService;
import com.example.ticketing.service.TicketService;
//import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class ticketingTest {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private ConcertService concertService;

    @Test
    @DisplayName("동시에 100명이 티켓 예매를 시도해도, 남은 수량이 정확히 차감되어야 한다")
    void 대규모_동시_예매_테스트() throws InterruptedException{
        //given 테스트할 동시 요청 수 설정
        int threadCount = 100;
        // 32개의 스레드를 가진 풀을 생성한다
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);

        //100개의 스레드가 준비될 때까지 기다렸다가 동시에 출발시키는 중개인 역할
        CountDownLatch latch = new CountDownLatch(threadCount);

        //when 멀티스레드로 동시 요청 타격
        for (int i =0; i< threadCount; i++ ){
            final String userId = "user_" + i;
            executorService.submit(()->{
               try{
                   String result = ticketService.reserveTicket(1L, userId);
                   System.out.println("User: " + userId + ", Result: " + result);
               } catch (Exception e){
                   System.out.println("User: " + userId + ", Exception: " + e.getMessage());
               } finally {
                   latch.countDown(); //하나의 스레드가 끝나면 카운트 다운
               }

            });
        }

        latch.await(); //100개의 스레드가 모두 끝날 때까지 대기

        //then 모든 요청 끝난 후 잔여 좌석 수가 정확히 차감되었는지 검증
        Concert concert = concertService.getConcert(1L);
        int reservedTickets = ticketService.getReservedTickets(1L);
        System.out.println("Reserved Tickets: " + reservedTickets);
        assertThat(reservedTickets).isEqualTo(100); //예약된 티켓 수가 100이어야 한다
        System.out.println("Final Available Seats: " + concert.getAvailableSeats());
        assertThat(concert.getAvailableSeats()).isEqualTo(0); //잔여 좌석이 0이어야 한다

    }
}
