package com.resolveiq.service.impl;

import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.TicketHistory;
import com.resolveiq.repository.TicketHistoryRepository;
import com.resolveiq.service.TicketHistoryService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketHistoryServiceImpl implements TicketHistoryService {

    private final TicketHistoryRepository ticketHistoryRepository;

    public TicketHistoryServiceImpl(
            TicketHistoryRepository ticketHistoryRepository) {
        this.ticketHistoryRepository = ticketHistoryRepository;
    }

    @Override
    public TicketHistory saveHistory(TicketHistory history) {
        return ticketHistoryRepository.save(history);
    }

    @Override
    public List<TicketHistory> getHistoryByTicket(Ticket ticket) {
        return ticketHistoryRepository
                .findByTicketOrderByChangedAtDesc(ticket);
    }
}