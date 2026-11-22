package com.resolveiq.repository;

import com.resolveiq.entity.Comment;
import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByTicketOrderByCreatedAtAsc(Ticket ticket);

    List<Comment> findByUser(User user);
}