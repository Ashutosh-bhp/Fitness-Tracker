package com.fitness.activity_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserValidationService {
    private final WebClient userServiceWebclient;
    public boolean validateUser(String UserId){
        log.info("Calling User Validation API for userId: {}", UserId);
        try {
            return Boolean.TRUE.equals(userServiceWebclient.get()
                    .uri("/api/users/{userId}/validate", UserId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block());
        }catch (WebClientResponseException e){
            if(e.getStatusCode()== HttpStatus.NOT_FOUND)
                throw new RuntimeException("User not found : " +UserId);
            else if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
                throw new RuntimeException("Invalid Request : "+ UserId);
            }
        }
        return false;
    }
}
