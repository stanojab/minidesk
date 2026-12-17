import java.util.List;

public record Ticket( long id, String title, String description, TicketStatus status, Priority priority){}
