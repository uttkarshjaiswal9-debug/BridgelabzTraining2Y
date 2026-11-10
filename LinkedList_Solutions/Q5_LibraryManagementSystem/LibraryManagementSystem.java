import java.util.Scanner;

public class LibraryManagementSystem {

    static class Book {
        String title;
        String author;
        String genre;
        int bookId;
        boolean available;
        Book next, prev;

        Book(String title, String author, String genre, int bookId, boolean available) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.bookId = bookId;
            this.available = available;
        }

        @Override
        public String toString() {
            return String.format("ID: %-4d | Title: %-22s | Author: %-16s | Genre: %-10s | %s",
                    bookId, title, author, genre, available ? "Available" : "Issued");
        }
    }

    static class BookList {
        private Book head, tail;
        private int size;

        boolean isEmpty() { return head == null; }

        Book findById(int id) {
            for (Book t = head; t != null; t = t.next)
                if (t.bookId == id) return t;
            return null;
        }

        void addAtBeginning(Book b) {
            if (isEmpty()) head = tail = b;
            else { b.next = head; head.prev = b; head = b; }
            size++;
        }

        void addAtEnd(Book b) {
            if (isEmpty()) head = tail = b;
            else { tail.next = b; b.prev = tail; tail = b; }
            size++;
        }

        boolean addAtPosition(Book b, int pos) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { addAtBeginning(b); return true; }
            if (pos == size + 1) { addAtEnd(b); return true; }
            Book t = head;
            for (int i = 1; i < pos - 1; i++) t = t.next;
            b.next = t.next;
            b.prev = t;
            t.next.prev = b;
            t.next = b;
            size++;
            return true;
        }

        boolean removeById(int id) {
            Book t = findById(id);
            if (t == null) return false;
            if (t == head && t == tail) head = tail = null;
            else if (t == head) { head = head.next; head.prev = null; }
            else if (t == tail) { tail = tail.prev; tail.next = null; }
            else { t.prev.next = t.next; t.next.prev = t.prev; }
            t.next = t.prev = null;
            size--;
            return true;
        }

        void searchByTitle(String title) {
            boolean found = false;
            for (Book t = head; t != null; t = t.next)
                if (t.title.equalsIgnoreCase(title)) { System.out.println(t); found = true; }
            if (!found) System.out.println("No book found with title: " + title);
        }

        void searchByAuthor(String author) {
            boolean found = false;
            for (Book t = head; t != null; t = t.next)
                if (t.author.equalsIgnoreCase(author)) { System.out.println(t); found = true; }
            if (!found) System.out.println("No book found by author: " + author);
        }

        boolean updateAvailability(int id, boolean status) {
            Book b = findById(id);
            if (b == null) return false;
            b.available = status;
            return true;
        }

        void displayForward() {
            if (isEmpty()) { System.out.println("Library is empty."); return; }
            System.out.println("---- Books (Forward) ----");
            for (Book t = head; t != null; t = t.next) System.out.println(t);
        }

        void displayReverse() {
            if (isEmpty()) { System.out.println("Library is empty."); return; }
            System.out.println("---- Books (Reverse) ----");
            for (Book t = tail; t != null; t = t.prev) System.out.println(t);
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

    static Book readBook(BookList list) {
        int id = readInt("Enter Book ID: ");
        if (list.findById(id) != null) { System.out.println("Book ID already exists!"); return null; }
        String title = readString("Enter Book Title: ");
        String author = readString("Enter Author: ");
        String genre = readString("Enter Genre: ");
        int a = readInt("Availability (1 = Available, 0 = Issued): ");
        return new Book(title, author, genre, id, a == 1);
    }

    public static void main(String[] args) {
        BookList list = new BookList();
        int choice;
        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book at Beginning");
            System.out.println("2. Add Book at End");
            System.out.println("3. Add Book at Specific Position");
            System.out.println("4. Remove Book by Book ID");
            System.out.println("5. Search by Book Title");
            System.out.println("6. Search by Author");
            System.out.println("7. Update Availability Status");
            System.out.println("8. Display Forward");
            System.out.println("9. Display Reverse");
            System.out.println("10. Count Total Books");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: { Book b = readBook(list); if (b != null) { list.addAtBeginning(b); System.out.println("Added."); } break; }
                case 2: { Book b = readBook(list); if (b != null) { list.addAtEnd(b); System.out.println("Added."); } break; }
                case 3: {
                    int pos = readInt("Enter position (1 to " + (list.count() + 1) + "): ");
                    Book b = readBook(list);
                    if (b != null) System.out.println(list.addAtPosition(b, pos) ? "Added." : "Invalid position!");
                    break;
                }
                case 4: System.out.println(list.removeById(readInt("Enter Book ID: ")) ? "Book removed." : "Book not found."); break;
                case 5: list.searchByTitle(readString("Enter Title: ")); break;
                case 6: list.searchByAuthor(readString("Enter Author: ")); break;
                case 7: {
                    int id = readInt("Enter Book ID: ");
                    int a = readInt("New status (1 = Available, 0 = Issued): ");
                    System.out.println(list.updateAvailability(id, a == 1) ? "Status updated." : "Book not found.");
                    break;
                }
                case 8: list.displayForward(); break;
                case 9: list.displayReverse(); break;
                case 10: System.out.println("Total books in library: " + list.count()); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
