package com.example.identityrisk.service;

import com.example.identityrisk.util.HmacUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TokenizationService {
  @Value("${app.hmacSecret}") String secret;
  public String tokenOf(String phoneNumber){
    String normalized = phoneNumber == null ? "" : phoneNumber.replaceAll("\\D", "");
    return HmacUtil.hmacSha256(secret, normalized);
  }
}
