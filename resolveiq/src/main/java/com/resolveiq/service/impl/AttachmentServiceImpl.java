package com.resolveiq.service.impl;

import com.resolveiq.entity.Attachment;
import com.resolveiq.entity.Ticket;
import com.resolveiq.repository.AttachmentRepository;
import com.resolveiq.service.AttachmentService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttachmentServiceImpl implements AttachmentService {

    private final AttachmentRepository attachmentRepository;

    public AttachmentServiceImpl(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    @Override
    public Attachment saveAttachment(Attachment attachment) {
        return attachmentRepository.save(attachment);
    }

    @Override
    public List<Attachment> getAttachmentsByTicket(Ticket ticket) {
        return attachmentRepository.findByTicket(ticket);
    }

    @Override
    public void deleteAttachment(Long id) {

        Attachment attachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Attachment not found with ID: " + id));

        attachmentRepository.delete(attachment);
    }
}