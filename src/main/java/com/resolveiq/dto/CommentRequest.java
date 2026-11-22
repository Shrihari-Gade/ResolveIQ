package com.resolveiq.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommentRequest {

    @NotBlank(message = "Comment message is required")
    @Size(max = 2000, message = "Comment cannot exceed 2000 characters")
    private String message;

    @NotNull(message = "Ticket ID is required")
    private Long ticketId;
}