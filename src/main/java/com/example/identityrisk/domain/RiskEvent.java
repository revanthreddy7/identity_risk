package com.example.identityrisk.domain;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity @Table(name="risk_events")
public class RiskEvent {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(nullable=false, length=128) private String token;
  private String deviceId;
  private String ip;
  @Column(nullable=false) private OffsetDateTime createdAt = OffsetDateTime.now();

  public RiskEvent(){}
  public RiskEvent(String token, String deviceId, String ip){
    this.token = token; this.deviceId = deviceId; this.ip = ip;
  }

  public Long getId(){ return id; }
  public String getToken(){ return token; }
  public void setToken(String t){ this.token = t; }
  public String getDeviceId(){ return deviceId; }
  public void setDeviceId(String d){ this.deviceId = d; }
  public String getIp(){ return ip; }
  public void setIp(String i){ this.ip = i; }
  public OffsetDateTime getCreatedAt(){ return createdAt; }
  public void setCreatedAt(OffsetDateTime c){ this.createdAt = c; }
}
