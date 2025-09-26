package com.example.identityrisk.api;

import com.example.identityrisk.domain.RiskScore;
import com.example.identityrisk.repo.RiskScoreRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class QueryResolver {
    private final RiskScoreRepository repo;
    public QueryResolver(RiskScoreRepository repo){ this.repo = repo; }

    @QueryMapping
    public RiskScore scoreByToken(@Argument String token){
        return repo.findTopByTokenOrderByCreatedAtDesc(token).orElse(null);
    }
}
