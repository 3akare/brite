package com.brite.domain.dtos.request;

import com.brite.domain.enums.EventStatusEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventRequestDto {
    @NotBlank(message = "name cannot be blank")
    private String name;
    @FutureOrPresent
    private LocalDateTime start;
    @FutureOrPresent
    private LocalDateTime end;
    @NotBlank(message = "venue cannot be blank")
    private String venue;
    @FutureOrPresent
    private LocalDateTime salesStart;
    @FutureOrPresent
    private LocalDateTime salesEnd;
    @NotNull(message = "status cannot be null")
    private EventStatusEnum status;
    @Valid
    @NotEmpty(message = "at least one ticket")
    private List<CreateTicketTypeRequestDto> ticketTypes = new ArrayList<>();
}