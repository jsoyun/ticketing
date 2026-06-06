package com.example.ticketing.repository;

import com.example.ticketing.entity.Concert;
import org.springframework.data.jpa.repository.JpaRepository;
// JpaRepository를 상속받아 Concert 엔티티에 대한 CRUD 작업을 수행할 수 있는 인터페이스
// 왜 인터페이스로 만드는가? Spring Data JPA는 인터페이스를 기반으로 구현체를 자동으로 생성하기 때문입니다.
public interface ConcertRepository extends JpaRepository<Concert, Long> {
}
