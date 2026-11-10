import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TicketReservationSystem {

    static class Ticket {
        int ticketId;
        String customerName;
        String movieName;
        String seatNumber;
        String bookingTime;
        Ticket next;

        Ticket(int ticketId, String customerName, String movieName, String seatNumber, String bookingTime) {
            this.ticketId = ticketId;
            this.customerName = customerName;
            this.movieName = movieName;
            this.seatNumber = seatNumber;
            this.bookingTime = bookingTime;
        }

        @Override
        public String toString() {
            return String.format("Ticket ID: %-4d | Customer: %-14s | Movie: %-18s | Seat: %-4s | Booked: %s",
                    ticketId, customerName, movieName, seatNumber, bookingTime);
        }
    }

    static class TicketList {
        private Ticket head, tail;
        private int size;

        boolean isEmpty() { return head == null; }

        boolean exists(int id) {
            if (isEmpty()) return false;
            Ticket t = head;
            do {
                if (t.ticketId == id) return true;
                t = t.next;
            } while (t != head);
            return false;
        }

        boolean seatTaken(String movie, String seat) {
            if (isEmpty()) return false;
            Ticket t = head;
            do {
                if (t.movieName.equalsIgnoreCase(movie) && t.seatNumber.equalsIgnoreCase(seat)) return true;
                t = t.next;
            } while (t != head);
            return false;
        }

        void addAtEnd(Ticket n) {
            if (isEmpty()) {
                head = tail = n;
                n.next = n;
            } else {
                tail.next = n;
                n.next = head;
                tail = n;
            }
            size++;
        }

        boolean removeById(int id) {
            if (isEmpty()) return false;
            Ticket prev = tail, cur = head;
            do {
                if (cur.ticketId == id) {
                    if (size == 1) {
                        head = tail = null;
                    } else {
                        prev.next = cur.next;
                        if (cur == head) head = cur.next;
                        if (cur == tail) tail = prev;
                    }
                    cur.next = null;
                    size--;
                    return true;
                }
                prev = cur;
                cur = cur.next;
            } while (cur != head);
            return false;
        }

        void display() {
            if (isEmpty()) { System.out.println("No tickets booked."); return; }
            System.out.println("---- Booked Tickets (" + size + ") ----");
            Ticket t = head;
            do {
                System.out.println(t);
                t = t.next;
            } while (t != head);
        }

        void searchByCustomer(String name) {
            boolean found = false;
            if (!isEmpty()) {
                Ticket t = head;
                do {
                    if (t.customerName.equalsIgnoreCase(name)) { System.out.println(t); found = true; }
                    t = t.next;
                } while (t != head);
            }
            if (!found) System.out.println("No ticket found for customer: " + name);
        }

        void searchByMovie(String movie) {
            boolean found = false;
            if (!isEmpty()) {
                Ticket t = head;
                do {
                    if (t.movieName.equalsIgnoreCase(movie)) { System.out.println(t); found = true; }
                    t = t.next;
                } while (t != head);
            }
            if (!found) System.out.println("No ticket found for movie: " + movie);
        }

        int count() { return size; }
    }

    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Invalid number, try again."); }
        }
    }

    static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        TicketList list = new TicketList();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        int choice;
        do {
            System.out.println("\n===== ONLINE TICKET RESERVATION SYSTEM =====");
            System.out.println("1. Book New Ticket (add at end)");
            System.out.println("2. Cancel Ticket by Ticket ID");
            System.out.println("3. Display All Tickets");
            System.out.println("4. Search by Customer Name");
            System.out.println("5. Search by Movie Name");
            System.out.println("6. Total Number of Booked Tickets");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    int id = readInt("Enter Ticket ID: ");
                    if (list.exists(id)) { System.out.println("Ticket ID already exists!"); break; }
                    String cust = readString("Enter Customer Name: ");
                    String movie = readString("Enter Movie Name: ");
                    String seat = readString("Enter Seat Number (e.g. A12): ");
                    if (list.seatTaken(movie, seat)) { System.out.println("Seat already booked for this movie!"); break; }
                    String time = LocalDateTime.now().format(fmt);
                    list.addAtEnd(new Ticket(id, cust, movie, seat, time));
                    System.out.println("Ticket booked at " + time);
                    break;
                }
                case 2: System.out.println(list.removeById(readInt("Enter Ticket ID: ")) ? "Ticket cancelled." : "Ticket not found."); break;
                case 3: list.display(); break;
                case 4: list.searchByCustomer(readString("Enter Customer Name: ")); break;
                case 5: list.searchByMovie(readString("Enter Movie Name: ")); break;
                case 6: System.out.println("Total booked tickets: " + list.count()); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
