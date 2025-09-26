package com.example.identityrisk.service;

import com.example.identityrisk.domain.RiskScore;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OutboxPublisher {
  private final KafkaTemplate<String, String> kafka;
  public OutboxPublisher(KafkaTemplate<String, String> kafka){ this.kafka = kafka; }

  public void publishScored(RiskScore score){
    String payload = String.format("{"token":"%s","score":%d,"tier":"%s"}",
            score.getToken(), score.getScore(), score.getTier());
    kafka.send("risk_scored", score.getToken(), payload);
  }
}
