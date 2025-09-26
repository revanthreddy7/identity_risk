package com.example.identityrisk.service;

import com.example.identityrisk.domain.RiskEvent;
import com.example.identityrisk.repo.RiskEventRepository;
import com.example.identityrisk.util.TimeWindows;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class FeatureService {
  private final RiskEventRepository repo;
  @SuppressWarnings("unused")
  private final StringRedisTemplate redis;

  public FeatureService(RiskEventRepository repo, StringRedisTemplate redis){
    this.repo = repo; this.redis = redis;
  }

  public List<RiskEvent> recentEvents(String token){
    OffsetDateTime since = TimeWindows.sinceHours(24);
    return repo.findRecent(token, since);
  }

  public int velocity5m(String token){
    var since = TimeWindows.sinceMinutes(5);
    return repo.findRecent(token, since).size();
  }

  public int velocity1h(String token){
    var since = TimeWindows.sinceHours(1);
    return repo.findRecent(token, since).size();
  }

  public boolean isNewToken(String token){
    return recentEvents(token).isEmpty();
  }
}
