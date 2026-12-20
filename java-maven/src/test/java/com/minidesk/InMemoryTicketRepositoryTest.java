package com.minidesk;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryTicketRepositoryTest {
    @Test
    void findAllIsSize1() {
        TicketRepository tickets = new InMemoryTicketRepository();
        tickets.save(new Ticket(2, "testTicketFindAll", "Testing purpose", TicketStatus.OPEN, Priority.HIGH));
        assertEquals(1,tickets.findAll().size());
    }
    @Test
    void findByIdReturnsSavedTicket(){
        TicketRepository tickets = new InMemoryTicketRepository();
        tickets.save(new Ticket(1, "testTicketFindAll", "Testing purpose", TicketStatus.OPEN, Priority.HIGH));
        assertTrue(tickets.findById(1)
                          .isPresent());
        assertFalse(tickets.findById(99)
                           .isPresent());
    }
    @Test
    void findByStatusRepo(){
        TicketRepository tickets = new InMemoryTicketRepository();
        tickets.save(new Ticket(1, "testTicketFindAll", "Testing purpose", TicketStatus.IN_PROGRESS, Priority.HIGH));
        tickets.save(new Ticket(2, "testTicketFindAll", "Testing purpose", TicketStatus.OPEN, Priority.HIGH));
        tickets.save(new Ticket(3, "testTicketFindAll", "Testing purpose", TicketStatus.OPEN, Priority.HIGH));
        assertEquals(2,tickets.findByStatus(TicketStatus.OPEN).size());
    }
    @Test
    void creatingWithBlankTitle(){
        Exception exception = assertThrows(IllegalArgumentException.class,()->new Ticket(1, "", "Testing purpose", TicketStatus.IN_PROGRESS, Priority.HIGH));
        assertEquals("Add a title!", exception.getMessage());
    }
    @Test
    void saveWithExistingIdReplacesOldTicket (){
        TicketRepository tickets = new InMemoryTicketRepository();
        tickets.save(new Ticket(1, "testTicketFindAll", "Testing purpose", TicketStatus.IN_PROGRESS, Priority.HIGH));
        tickets.save(new Ticket(1, "secondTestTicketWIthSameId", "Testing purpose", TicketStatus.RESOLVED, Priority.HIGH));
        assertEquals(1, tickets.findAll().size());
        assertEquals("secondTestTicketWIthSameId",tickets.findById(1).orElseThrow().title());

    }
}
