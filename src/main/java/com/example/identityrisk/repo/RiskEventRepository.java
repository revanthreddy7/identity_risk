package com.example.identityrisk.repo;

import com.example.identityrisk.domain.RiskEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.OffsetDateTime;
import java.util.List;

public interface RiskEventRepository extends JpaRepository<RiskEvent, Long> {
  @Query("select e from RiskEvent e where e.token = :token and e.createdAt >= :since order by e.createdAt desc")
  List<RiskEvent> findRecent(String token, OffsetDateTime since);
}
