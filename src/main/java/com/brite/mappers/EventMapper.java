package com.brite.mappers;

import com.brite.domain.CreateEventRequest;
import com.brite.domain.CreateTicketTypeRequest;
import com.brite.domain.dtos.request.CreateEventRequestDto;
import com.brite.domain.dtos.response.CreateEventResponseDto;
import com.brite.domain.entities.Event;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {
    CreateTicketTypeRequest fromDto(CreateTicketTypeRequest dto);
    CreateEventRequest fromDto(CreateEventRequestDto dto);
    CreateEventResponseDto toDto(Event event);
}
