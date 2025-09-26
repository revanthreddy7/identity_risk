package com.example.identityrisk.util;

import java.time.OffsetDateTime;
import java.time.Duration;

public class TimeWindows {
  public static OffsetDateTime sinceMinutes(int m){ return OffsetDateTime.now().minusMinutes(m); }
  public static OffsetDateTime sinceHours(int h){ return OffsetDateTime.now().minusHours(h); }
  public static long secondsBetween(OffsetDateTime a, OffsetDateTime b){ return Duration.between(a,b).abs().toSeconds(); }
}
