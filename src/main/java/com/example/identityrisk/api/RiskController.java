package com.example.identityrisk.api;

import com.example.identityrisk.service.ScoringService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/risk")
public class RiskController {
    private final ScoringService scoring;

    public RiskController(ScoringService scoring) {
        this.scoring = scoring;
    }

    public record ScoreRequest(@NotBlank String phoneNumber, String deviceId, String ip) {}

    @PostMapping("/score")
    public ResponseEntity<Map<String,Object>> score(@RequestBody ScoreRequest req) {
        var result = scoring.scoreNow(req.phoneNumber(), req.deviceId(), req.ip());
        return ResponseEntity.ok(result);
    }
}
