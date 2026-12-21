package com.minidesk.backend.ticket;
import java.util.List;
import java.util.Optional;

public interface TicketRepository {
    List<Ticket> findAll();

    Optional<Ticket> findById(long id);

    List<Ticket> findByStatus(TicketStatus status);

    void save(Ticket ticket);
}
