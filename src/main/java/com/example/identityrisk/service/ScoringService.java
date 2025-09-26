package com.example.identityrisk.service;

import com.example.identityrisk.domain.RiskEvent;
import com.example.identityrisk.domain.RiskScore;
import com.example.identityrisk.repo.RiskEventRepository;
import com.example.identityrisk.repo.RiskScoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ScoringService {
  private final TokenizationService tok;
  private final FeatureService features;
  private final RiskScoreRepository scores;
  private final RiskEventRepository events;
  private final OutboxPublisher outbox;

  public ScoringService(TokenizationService tok, FeatureService features, RiskScoreRepository scores,
                        RiskEventRepository events, OutboxPublisher outbox){
    this.tok = tok; this.features = features; this.scores = scores; this.events = events; this.outbox = outbox;
  }

  @Transactional
  public Map<String, Object> scoreNow(String phoneNumber, String deviceId, String ip){
    String token = tok.tokenOf(phoneNumber);
    // persist a minimal event for feature windows
    events.save(new RiskEvent(token, deviceId, ip));

    int v5 = features.velocity5m(token);
    int v1h = features.velocity1h(token);
    boolean isNew = features.isNewToken(token);

    int score = 0;
    List<String> reasons = new ArrayList<>();

    if (v5 >= 5) { score += 35; reasons.add("BURST_5M"); }
    else if (v5 >= 3) { score += 20; }

    if (v1h >= 12) { score += 25; reasons.add("BURST_1H"); }
    else if (v1h >= 6) { score += 10; }

    if (isNew) { score += 10; reasons.add("NEW_TOKEN"); }

    score = Math.max(0, Math.min(100, score));
    String tier = (score >= 70) ? "HIGH" : (score >= 40) ? "MEDIUM" : "LOW";

    var saved = scores.save(new RiskScore(token, score, tier, reasons));
    outbox.publishScored(saved);

    return Map.of(
      "token", token,
      "score", score,
      "tier", tier,
      "reasons", reasons,
      "createdAt", saved.getCreatedAt().toString()
    );
  }
}
