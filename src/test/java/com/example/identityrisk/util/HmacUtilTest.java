package com.example.identityrisk.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HmacUtilTest {
  @Test
  void deterministic() {
    String a = HmacUtil.hmacSha256("s", "123456");
    String b = HmacUtil.hmacSha256("s", "123456");
    assertEquals(a, b);
  }
}
