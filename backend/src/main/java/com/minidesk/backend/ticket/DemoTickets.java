package com.minidesk.backend.ticket;

import org.springframework.stereotype.Component;

@Component
public class DemoTickets {
    private final TicketRepository ticketRepository;

    public DemoTickets(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
        ticketRepository.save(new Ticket(
                1L,
                "Login page crashes on mobile",
                "Users on iOS Safari experience a blank screen when tapping submit.",
                TicketStatus.OPEN,
                Priority.HIGH
        ));

        ticketRepository.save(new Ticket(
                2L,
                "Update footer copyright year",
                "Change the copyright text in the main layout footer to the current year.",
                TicketStatus.IN_PROGRESS,
                Priority.LOW
        ));

        ticketRepository.save(new Ticket(
                3L,
                "Export report to CSV fails",
                "Timeout error occurs when exporting more than 10,000 records.",
                TicketStatus.OPEN,
                Priority.MEDIUM
        ));
    }
}
