package com.resolveiq.service;

import com.resolveiq.entity.Comment;
import com.resolveiq.entity.Ticket;
import com.resolveiq.entity.User;

import java.util.List;

public interface CommentService {

    Comment addComment(Comment comment);

    List<Comment> getCommentsByTicket(Ticket ticket);

    List<Comment> getCommentsByUser(User user);

    void deleteComment(Long id);
}