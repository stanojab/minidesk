package com.minidesk.backend.ticket;
record Ticket(long id, String title, String description, TicketStatus status, Priority priority) {
    Ticket {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Add a title!");
        }
    }
}
