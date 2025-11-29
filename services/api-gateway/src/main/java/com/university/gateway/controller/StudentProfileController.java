package com.university.gateway.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentProfileController {

    private final WebClient.Builder webClientBuilder;

    @Value("${services.student.url:http://localhost:3001}")
    private String studentServiceUrl;

    @Value("${services.grade.url:http://localhost:8002}")
    private String gradeServiceUrl;

    public StudentProfileController(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @GetMapping("/{id}/full-profile")
    public Mono<Map<String, Object>> getFullProfile(@PathVariable("id") String studentId,
                                                    ServerHttpRequest request) {
        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        WebClient studentClient = webClientBuilder.baseUrl(studentServiceUrl).build();
        WebClient gradeClient = webClientBuilder.baseUrl(gradeServiceUrl).build();

        Mono<Map> studentMono = studentClient.get()
                .uri(uriBuilder -> uriBuilder.path("/students/{id}").build(studentId))
                .headers(headers -> addAuthHeader(headers, authHeader))
                .retrieve()
                .bodyToMono(Map.class);

        Mono<Map> gradesMono = gradeClient.get()
                .uri(uriBuilder -> uriBuilder.path("/grades/student/{id}").build(studentId))
                .headers(headers -> addAuthHeader(headers, authHeader))
                .retrieve()
                .bodyToMono(Map.class);

        return Mono.zip(studentMono, gradesMono)
                .map(tuple -> Map.of("student", tuple.getT1(), "grades", tuple.getT2()));
    }

    private void addAuthHeader(HttpHeaders headers, String authHeader) {
        if (authHeader != null && !authHeader.isBlank()) {
            headers.set(HttpHeaders.AUTHORIZATION, authHeader);
        }
    }
}