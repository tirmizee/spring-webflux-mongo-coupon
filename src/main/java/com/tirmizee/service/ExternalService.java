package com.tirmizee.service;

import com.tirmizee.service.model.ExternalRequest;
import com.tirmizee.service.model.ExternalResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@Service
public class ExternalService {

    public Mono<ExternalResponse> register(ExternalRequest request) {
        return WebClient.builder()
                .baseUrl("http://localhost:8000")
                .defaultHeader(CONTENT_TYPE, APPLICATION_JSON_VALUE)
                .build()
                .post()
                .uri("/register")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(ExternalResponse.class);
    }

}
