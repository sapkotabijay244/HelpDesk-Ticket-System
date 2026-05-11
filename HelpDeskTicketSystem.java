import java.util.ArrayList;
import java.util.Scanner;

class Ticket {
    int id;
    String issue;
    String priority;
    boolean resolved;

    Ticket(int id, String issue, String priority) {
        this.id = id;
        this.issue = issue;
        this.priority = priority;
        this.resolved = false;
    }

    void displayTicket() {
        System.out.println("Ticket ID: " + id);
        System.out.println("Issue: " + issue);
        System.out.println("Priority: " + priority);
        System.out.println("Resolved: " + resolved);
        System.out.println("----------------------------");
    }
}

public class HelpDeskTicketSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Ticket> tickets = new ArrayList<>();

        int choice;
        int ticketId = 1;

        do {

            System.out.println("\n=== HELP DESK TICKET SYSTEM ===");
            System.out.println("1. Create Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Resolve Ticket");
            System.out.println("4. Delete Ticket");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter issue description: ");
                    String issue = scanner.nextLine();

                    System.out.print("Enter priority (Low/Medium/High): ");
                    String priority = scanner.nextLine();

                    Ticket newTicket = new Ticket(ticketId, issue, priority);

                    tickets.add(newTicket);

                    System.out.println("Ticket created successfully.");

                    ticketId++;

                    break;

                case 2:

                    if (tickets.isEmpty()) {
                        System.out.println("No tickets available.");
                    } else {

                        for (Ticket ticket : tickets) {
                            ticket.displayTicket();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Ticket ID to resolve: ");
                    int resolveId = scanner.nextInt();

                    boolean found = false;

                    for (Ticket ticket : tickets) {

                        if (ticket.id == resolveId) {

                            ticket.resolved = true;

                            System.out.println("Ticket resolved.");

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Ticket not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Ticket ID to delete: ");
                    int deleteId = scanner.nextInt();

                    Ticket removeTicket = null;

                    for (Ticket ticket : tickets) {

                        if (ticket.id == deleteId) {

                            removeTicket = ticket;
                        }
                    }

                    if (removeTicket != null) {

                        tickets.remove(removeTicket);

                        System.out.println("Ticket deleted.");

                    } else {

                        System.out.println("Ticket not found.");
                    }

                    break;

                case 5:

                    System.out.println("Exiting system...");

                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }
}