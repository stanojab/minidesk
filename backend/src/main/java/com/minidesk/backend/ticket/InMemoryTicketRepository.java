package com.minidesk.backend.ticket;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class InMemoryTicketRepository implements TicketRepository {
    private List<Ticket> tickets = new ArrayList<>();

    @Override
    public List<Ticket> findAll() {
        return List.copyOf(tickets);
    }
//findFirst returns the Optional object
    @Override
    public Optional<Ticket> findById(long id) {
        return tickets.stream().filter(t->t.id()==id).findFirst();
    }

    @Override
    public List<Ticket> findByStatus(TicketStatus status) {
        return tickets.stream().filter(t->t.status()==status).toList();
    }

    @Override
    public void save(Ticket ticket) {
        tickets.removeIf(t-> t.id()==ticket.id());
        tickets.add(ticket);
    }
}
