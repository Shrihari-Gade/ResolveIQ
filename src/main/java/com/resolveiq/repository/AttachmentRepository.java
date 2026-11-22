package com.resolveiq.repository;

import com.resolveiq.entity.Attachment;
import com.resolveiq.entity.Ticket;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {

    List<Attachment> findByTicket(Ticket ticket);
}