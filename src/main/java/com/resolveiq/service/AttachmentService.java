package com.resolveiq.service;

import com.resolveiq.entity.Attachment;
import com.resolveiq.entity.Ticket;

import java.util.List;

public interface AttachmentService {

    Attachment saveAttachment(Attachment attachment);

    List<Attachment> getAttachmentsByTicket(Ticket ticket);

    void deleteAttachment(Long id);
}