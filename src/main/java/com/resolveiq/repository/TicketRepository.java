package com.resolveiq.repository;

import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.TicketStatus;
import com.resolveiq.entity.TicketPriority;
import com.resolveiq.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByCreatedBy(User user);

    List<Ticket> findByAssignedTo(User user);

    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByPriority(TicketPriority priority);

    List<Ticket> findByCreatedByAndStatus(User user, TicketStatus status);
}