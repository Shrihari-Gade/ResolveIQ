package com.resolveiq.service;

import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.TicketHistory;

import java.util.List;

public interface TicketHistoryService {

    TicketHistory saveHistory(TicketHistory history);

    List<TicketHistory> getHistoryByTicket(Ticket ticket);
}