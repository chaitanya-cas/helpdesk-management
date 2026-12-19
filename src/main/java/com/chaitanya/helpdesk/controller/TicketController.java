package com.chaitanya.helpdesk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chaitanya.helpdesk.dto.TicketStatusUpdateRequest;
import com.chaitanya.helpdesk.entity.Ticket;
import com.chaitanya.helpdesk.enums.TicketPriority;
import com.chaitanya.helpdesk.enums.TicketStatus;
import com.chaitanya.helpdesk.service.TicketService;
import org.springframework.data.domain.Page;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    // Constructor Injection
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // 1. Create Ticket
    @PostMapping
    public ResponseEntity<Ticket> createTicket(@Valid @RequestBody Ticket ticket) {

        Ticket savedTicket = ticketService.createTicket(ticket);

        return new ResponseEntity<>(savedTicket, HttpStatus.CREATED);
    }

    // 2. Get All Tickets
    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {

        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    // 3. Get Ticket By ID
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {

        return ResponseEntity.ok(ticketService.getTicketById(id));
    }

    // 4. Update Ticket
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(
            @PathVariable Long id,
           @Valid @RequestBody Ticket ticket) {

        return ResponseEntity.ok(ticketService.updateTicket(id, ticket));
    }

    // 5. Delete Ticket
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTicket(@PathVariable Long id) {

        ticketService.deleteTicket(id);

        return ResponseEntity.ok("Ticket deleted successfully!");
    }
    
 // Update Ticket Status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Ticket> updateTicketStatus(
            @PathVariable Long id,
            @Valid @RequestBody TicketStatusUpdateRequest request) {

        Ticket updatedTicket = ticketService.updateTicketStatus(
                id, request.getStatus());

        return ResponseEntity.ok(updatedTicket);
    }
    
 // Search tickets by priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Ticket>> getTicketsByPriority(
            @PathVariable TicketPriority priority) {

        return ResponseEntity.ok(
                ticketService.getTicketsByPriority(priority));
    }

    // Search tickets by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Ticket>> getTicketsByStatus(
            @PathVariable TicketStatus status) {

        return ResponseEntity.ok(
                ticketService.getTicketsByStatus(status));
    }

    // Search tickets by priority and status
    @GetMapping("/search")
    public ResponseEntity<List<Ticket>> getTicketsByPriorityAndStatus(
            @RequestParam TicketPriority priority,
            @RequestParam TicketStatus status) {

        return ResponseEntity.ok(
                ticketService.getTicketsByPriorityAndStatus(priority, status));
    }
    
    @GetMapping("/paginated")
    public ResponseEntity<Page<Ticket>> getAllTicketsPaginated(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "createdAt") String sortBy,

            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                ticketService.getAllTicketsPaginated(
                        page, size, sortBy, direction
                )
        );
    }
    
 // Search tickets by employee name
    @GetMapping("/search/name")
    public ResponseEntity<List<Ticket>> searchByEmployeeName(
            @RequestParam String employeeName) {

        return ResponseEntity.ok(
                ticketService.searchByEmployeeName(employeeName)
        );
    }

    // Search tickets by email
    @GetMapping("/search/email")
    public ResponseEntity<List<Ticket>> searchByEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(
                ticketService.searchByEmail(email)
        );
    }

    // Search tickets by issue title
    @GetMapping("/search/title")
    public ResponseEntity<List<Ticket>> searchByIssueTitle(
            @RequestParam String issueTitle) {

        return ResponseEntity.ok(
                ticketService.searchByIssueTitle(issueTitle)
        );
    }
}