package com.example.identityrisk.domain;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.List;

@Entity @Table(name="risk_scores")
public class RiskScore {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(nullable=false, length=128) private String token;
  private int score;
  private String tier;
  @ElementCollection private List<String> reasons;
  @Column(nullable=false) private OffsetDateTime createdAt = OffsetDateTime.now();

  public RiskScore(){}
  public RiskScore(String token, int score, String tier, List<String> reasons){
    this.token = token; this.score = score; this.tier = tier; this.reasons = reasons;
  }

  public Long getId(){ return id; }
  public String getToken(){ return token; }
  public void setToken(String t){ this.token = t; }
  public int getScore(){ return score; }
  public void setScore(int s){ this.score = s; }
  public String getTier(){ return tier; }
  public void setTier(String t){ this.tier = t; }
  public List<String> getReasons(){ return reasons; }
  public void setReasons(List<String> r){ this.reasons = r; }
  public OffsetDateTime getCreatedAt(){ return createdAt; }
  public void setCreatedAt(OffsetDateTime c){ this.createdAt = c; }
}
