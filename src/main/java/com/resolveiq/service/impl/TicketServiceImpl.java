package com.resolveiq.service.impl;

import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.TicketStatus;
import com.resolveiq.entity.User;
import com.resolveiq.repository.TicketRepository;
import com.resolveiq.service.TicketService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    @Override
    public List<Ticket> getTicketsByEmployee(User user) {
        return ticketRepository.findByCreatedBy(user);
    }

    @Override
    public List<Ticket> getTicketsByAgent(User user) {
        return ticketRepository.findByAssignedTo(user);
    }

    @Override
    public Ticket updateTicketStatus(Long id, TicketStatus status) {

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Ticket not found with ID: " + id));

        ticket.setStatus(status);

        return ticketRepository.save(ticket);
    }

    @Override
    public void deleteTicket(Long id) {

        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Ticket not found with ID: " + id));

        ticketRepository.delete(ticket);
    }
}