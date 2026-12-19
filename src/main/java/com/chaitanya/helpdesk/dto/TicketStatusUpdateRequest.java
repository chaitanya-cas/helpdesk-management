package com.chaitanya.helpdesk.dto;

import com.chaitanya.helpdesk.enums.TicketStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketStatusUpdateRequest {

    @NotNull(message = "Ticket status is required")
    private TicketStatus status;

}