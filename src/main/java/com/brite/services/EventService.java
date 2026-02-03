package com.brite.services;

import com.brite.domain.CreateEventRequest;
import com.brite.domain.entities.Event;

import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest request);

}
