package com.chaitanya.helpdesk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chaitanya.helpdesk.entity.Ticket;
import com.chaitanya.helpdesk.enums.TicketPriority;
import com.chaitanya.helpdesk.enums.TicketStatus;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Find tickets by priority
    List<Ticket> findByPriority(TicketPriority priority);

    // Find tickets by status
    List<Ticket> findByStatus(TicketStatus status);

    // Find tickets by priority and status
    List<Ticket> findByPriorityAndStatus(
            TicketPriority priority,
            TicketStatus status);
    
 // Search tickets by employee name
    List<Ticket> findByEmployeeNameContainingIgnoreCase(String employeeName);

    // Search tickets by email
    List<Ticket> findByEmailContainingIgnoreCase(String email);

    // Search tickets by issue title
    List<Ticket> findByIssueTitleContainingIgnoreCase(String issueTitle);

}