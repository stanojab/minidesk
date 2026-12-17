import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Ticket> tickets = new ArrayList<>(List.of(
                new Ticket(1, "work", "Fix login bug", TicketStatus.IN_PROGRESS, Priority.HIGH),
                new Ticket(2, "home", "Pay bills", TicketStatus.OPEN, Priority.MEDIUM),
                new Ticket(3, "work", "Update docs", TicketStatus.RESOLVED, Priority.LOW),
                new Ticket(4, "personal", "Book dentist", TicketStatus.OPEN, Priority.MEDIUM),
                new Ticket(5, "work", "Deploy server", TicketStatus.IN_PROGRESS, Priority.HIGH)
        ));
        System.out.print(tickets.size());
        int numOfOpenTickets=0;
        for(Ticket ticket :tickets){
            System.out.print(ticket.title());
            if(ticket.status()==TicketStatus.OPEN){
                numOfOpenTickets++;
            }
            System.out.print(numOfOpenTickets);
            if(ticket.status()!=TicketStatus.RESOLVED && ticket.priority()==Priority.HIGH){
                System.out.print(ticket);
            }
        }
    }
}

