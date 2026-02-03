package com.brite.controllers;

import com.brite.domain.CreateEventRequest;
import com.brite.domain.dtos.request.CreateEventRequestDto;
import com.brite.domain.dtos.response.CreateEventResponseDto;
import com.brite.domain.entities.Event;
import com.brite.mappers.EventMapper;
import com.brite.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;
    private final EventMapper eventMapper;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(
            @RequestBody CreateEventRequestDto requestDto,
            @AuthenticationPrincipal Jwt jwt){
        CreateEventRequest createEventRequest = eventMapper.fromDto(requestDto);
        UUID userId = UUID.fromString(jwt.getSubject());
        Event event = eventService.createEvent(userId, createEventRequest);
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(event);
        return new ResponseEntity<>(createEventResponseDto, HttpStatus.CREATED);
    }
}
