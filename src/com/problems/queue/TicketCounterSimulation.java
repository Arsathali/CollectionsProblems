import java.util.*;

class Person {
    String name;
    int tickets;

    Person(String name, int tickets) {
        this.name = name;
        this.tickets = tickets;
    }
}

public class TicketCounterSimulation {
    public static void main(String[] args) {
        Queue<Person> queue = new LinkedList<>();

        //adding
        queue.add(new Person("Alice", 2));
        queue.add(new Person("Bob", 1));
        queue.add(new Person("Charlie", 3));

        serveTickets(queue);
    }

    static void serveTickets(Queue<Person> queue) {
        while (!queue.isEmpty()) {
            Person current = queue.poll(); 
            System.out.println(current.name + " is buying " + current.tickets + " ticket(s).");

            for (int i = 1; i <= current.tickets; i++) {
                System.out.println("  Ticket " + i + " issued to " + current.name);
            }
            System.out.println(current.name + " done");
            System.out.println();
        }
    }
}
