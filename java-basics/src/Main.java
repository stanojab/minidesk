import javax.swing.text.html.HTML;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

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


        //high priprit and not resolved
        List<Ticket> highPriorityNotResolvedTicketsTitles = tickets.stream()
                                                                   .filter(f -> f.status() != TicketStatus.RESOLVED)
                                                                   .filter(f -> f.priority() == Priority.HIGH)
                                                                   .toList();
        Map<TicketStatus, List<Ticket>> byStatus = tickets.stream()
                                                          .collect(Collectors.groupingBy(t -> t.status()));

        try {
            Ticket noTitleTicket = new Ticket(6, "", "Fix login bug", TicketStatus.IN_PROGRESS, Priority.HIGH);
        } catch (IllegalArgumentException e) {
            System.out.println("Error" + e.getMessage());
        }
        Optional<Ticket> ID1 = findById(tickets, 1);
        Optional<Ticket> nonValidID = findById(tickets, 111);
        System.out.println(ID1);
        System.out.println(nonValidID);
        if (ID1.isPresent()) {
            System.out.println(ID1.get()
                                  .title());
        } else {
            System.out.println("not found");
        }
        if (nonValidID.isPresent()) {
            System.out.println(nonValidID.get()
                                         .title());
        } else {
            System.out.println("not found");
        }

        System.out.println(nonValidID.map(t -> t.title())
                                     .orElse("not found0000"));
        List<Shape> shapes = List.of(new Square(5), new Circle(2));
        for (Shape shape : shapes){
            System.out.println(shape.area());
        }
        Tagged<Integer> age = new Tagged<>("age", 23);
        Tagged<Priority> urgency  = new Tagged<>("urgency", Priority.HIGH);
        Tagged<Shape> room = new Tagged<>("room", new Square (2));
        Pair<String,Integer> NumberPair= new Pair<>("a number: ",2);

//        System.out.println(age.tag() + age.item());
//        System.out.println(urgency.tag() + urgency.item());
//        System.out.println(room.tag() + room.item().area());
//        System.out.println(NumberPair.first() + NumberPair.second());

        TicketRepository ticketRepo= new InMemoryTicketRepository();
        for(Ticket  ticket : tickets){
            ticketRepo.save(ticket);
        }
        System.out.println(ticketRepo.findAll().size());
        System.out.println(ticketRepo.findById(3));
        System.out.println(ticketRepo.findById(99));
        System.out.println(ticketRepo.findByStatus(TicketStatus.OPEN));
//        System.out.println(byStatus);
//        System.out.println(byStatus.get(TicketStatus.OPEN));
//        System.out.println(byStatus.get(TicketStatus.RESOLVED));
//        printTitles(highPriorityNotResolvedTicketsTitles);
//        System.out.println(countByStatus2(tickets, TicketStatus.OPEN));
//        System.out.println(countByStatus(tickets, TicketStatus.OPEN));

    }

    static Optional<Ticket> findById(List<Ticket> tickets, long id) {
        return tickets.stream()
                      .filter(f -> f.id() == id)
                      .findFirst();
    }

    static int countByStatus(List<Ticket> tickets, TicketStatus status) {
        int count = 0;
        for (Ticket ticket : tickets) {
            if (ticket.status() == status) {
                count++;
            }
        }
        return count;
    }

    static long countByStatus2(List<Ticket> tickets, TicketStatus status) {
        return tickets.stream()
                      .filter(f -> f.status() == status)
                      .count();

    }

    static void printTitles(List<Ticket> tickets) {
        for (Ticket ticket : tickets) {
            System.out.println(ticket.title());
        }
    }

    interface Shape {
        double area();
    }



}



