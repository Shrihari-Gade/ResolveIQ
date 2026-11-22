package com.resolveiq.service;

import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.TicketStatus;
import com.resolveiq.entity.User;

import java.util.List;
import java.util.Optional;

public interface TicketService {

    Ticket createTicket(Ticket ticket);

    List<Ticket> getAllTickets();

    Optional<Ticket> getTicketById(Long id);

    List<Ticket> getTicketsByEmployee(User user);

    List<Ticket> getTicketsByAgent(User user);

    Ticket updateTicketStatus(Long id, TicketStatus status);

    void deleteTicket(Long id);
}