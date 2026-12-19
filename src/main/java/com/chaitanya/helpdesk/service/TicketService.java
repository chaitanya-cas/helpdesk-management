package com.chaitanya.helpdesk.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Service;

import com.chaitanya.helpdesk.entity.Ticket;
import com.chaitanya.helpdesk.enums.TicketPriority;
import com.chaitanya.helpdesk.enums.TicketStatus;
import com.chaitanya.helpdesk.exception.ResourceNotFoundException;
import com.chaitanya.helpdesk.repository.TicketRepository;

@Service
public class TicketService {
	
	private final TicketRepository ticketRepository;

	public TicketService(TicketRepository ticketRepository) {
		super();
		this.ticketRepository = ticketRepository;
	}
	
	//Create Ticket
	public Ticket createTicket(Ticket ticket) {
		return ticketRepository.save(ticket);
	}

	// Get All Tickets
	public List<Ticket> getAllTickets(){
		return ticketRepository.findAll();
	}
	
	//Get Ticket By ID
	public Ticket getTicketById(Long id) {
		return ticketRepository.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException(
						"Ticket Not found with ID: "+id));	
	}
	
	//Update Ticket
	public Ticket updateTicket(Long id, Ticket updatTicket) {
		
		Ticket existingTicket = getTicketById(id);
		
		existingTicket.setEmployeeName(updatTicket.getEmployeeName());
		existingTicket.setEmail(updatTicket.getEmail());
		existingTicket.setIssueTitle(updatTicket.getIssueTitle());
		existingTicket.setDescription(updatTicket.getDescription());
		existingTicket.setPriority(updatTicket.getPriority());
		existingTicket.setStatus(updatTicket.getStatus());
		
		return ticketRepository.save(existingTicket);
	}
	
	//Delete Ticket
	public void deleteTicket(Long id) {
		Ticket ticket = getTicketById(id);
		
		ticketRepository.delete(ticket);
	}
	
	// Update Ticket Status
	public Ticket updateTicketStatus(Long id, TicketStatus status) {

	    Ticket ticket = getTicketById(id);

	    ticket.setStatus(status);

	    return ticketRepository.save(ticket);
	}
	
	// Search tickets by priority
	public List<Ticket> getTicketsByPriority(TicketPriority priority) {
	    return ticketRepository.findByPriority(priority);
	}

	// Search tickets by status
	public List<Ticket> getTicketsByStatus(TicketStatus status) {
	    return ticketRepository.findByStatus(status);
	}

	// Search tickets by priority and status
	public List<Ticket> getTicketsByPriorityAndStatus(
	        TicketPriority priority,
	        TicketStatus status) {

	    return ticketRepository.findByPriorityAndStatus(priority, status);
	}
	
	public Page<Ticket> getAllTicketsPaginated(
	        int page,
	        int size,
	        String sortBy,
	        String direction) {

	    Sort sort = direction.equalsIgnoreCase("desc")
	            ? Sort.by(sortBy).descending()
	            : Sort.by(sortBy).ascending();

	    Pageable pageable = PageRequest.of(page, size, sort);

	    return ticketRepository.findAll(pageable);
	}
	
	// Search by employee name
	public List<Ticket> searchByEmployeeName(String employeeName) {
	    return ticketRepository.findByEmployeeNameContainingIgnoreCase(employeeName);
	}

	// Search by email
	public List<Ticket> searchByEmail(String email) {
	    return ticketRepository.findByEmailContainingIgnoreCase(email);
	}

	// Search by issue title
	public List<Ticket> searchByIssueTitle(String issueTitle) {
	    return ticketRepository.findByIssueTitleContainingIgnoreCase(issueTitle);
	}
}
