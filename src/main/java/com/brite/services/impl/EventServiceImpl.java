package com.brite.services.impl;

import com.brite.domain.CreateEventRequest;
import com.brite.domain.entities.Event;
import com.brite.domain.entities.TicketType;
import com.brite.domain.entities.User;
import com.brite.exceptions.UserNotFoundException;
import com.brite.repositories.EventRepository;
import com.brite.repositories.UserRepository;
import com.brite.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Override
    public Event createEvent(UUID organizerId, CreateEventRequest request) {
        User organizer = userRepository.findById(organizerId).orElseThrow(
                () -> new UserNotFoundException(String.format("User with ID '%s' not found", organizerId))
        );

        List<TicketType> ticketTypeList = request.getTicketTypes().stream().map(
                ticketType -> {
                    TicketType ticketTypeToCreate = new TicketType();
                    ticketTypeToCreate.setName(ticketType.getName());
                    ticketTypeToCreate.setPrice(ticketType.getPrice());
                    ticketTypeToCreate.setDescription(ticketType.getDescription());
                    ticketTypeToCreate.setTotalAvailable(ticketType.getTotalAvailable());
                    return ticketTypeToCreate;
                }
        ).toList();

        Event event = new Event();
        event.setName(request.getName());
        event.setStart(request.getStart());
        event.setEnd(request.getEnd());
        event.setVenue(request.getVenue());
        event.setSalesStart(request.getSalesStart());
        event.setSalesEnd(request.getSalesEnd());
        event.setStatus(request.getStatus());
        event.setOrganizer(organizer);
        event.setTicketTypes(ticketTypeList);
        return eventRepository.save(event);
    }
}
