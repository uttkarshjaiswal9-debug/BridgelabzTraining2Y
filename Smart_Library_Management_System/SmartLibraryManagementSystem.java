class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    public void addHistory(Book book) {
        HistoryNode node = new HistoryNode(book);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    public boolean removeHistory(int bookId) {
        HistoryNode temp = head;
        while (temp != null && temp.data.bookId != bookId) {
            temp = temp.next;
        }
        if (temp == null) {
            return false;
        }
        if (temp == head && temp == tail) {
            head = tail = null;
        } else if (temp == head) {
            head = head.next;
            head.prev = null;
        } else if (temp == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
        temp.prev = null;
        temp.next = null;
        return true;
    }

    public void displayForward() {
        if (head == null) {
            System.out.println("History (Forward): History is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("History (Forward): ");
        HistoryNode temp = head;
        while (temp != null) {
            sb.append("[").append(temp.data.bookId).append("] ").append(temp.data.title);
            if (temp.next != null) {
                sb.append(" <-> ");
            }
            temp = temp.next;
        }
        System.out.println(sb);
    }

    public void displayBackward() {
        if (tail == null) {
            System.out.println("History (Backward): History is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("History (Backward): ");
        HistoryNode temp = tail;
        while (temp != null) {
            sb.append("[").append(temp.data.bookId).append("] ").append(temp.data.title);
            if (temp.prev != null) {
                sb.append(" <-> ");
            }
            temp = temp.prev;
        }
        System.out.println(sb);
    }
}

class ReturnStack {
    private static class StackNode {
        Book data;
        StackNode next;

        StackNode(Book data) {
            this.data = data;
        }
    }

    private StackNode top;

    public void returnBook(Book book) {
        StackNode node = new StackNode(book);
        node.next = top;
        top = node;
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book book = top.data;
        top = top.next;
        return book;
    }

    public Book peekTopReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        return top.data;
    }
}

class ReservationQueue {
    private static class QueueNode {
        String studentName;
        QueueNode next;

        QueueNode(String studentName) {
            this.studentName = studentName;
        }
    }

    private QueueNode front;
    private QueueNode rear;

    public void joinWaitlist(String studentName) {
        QueueNode node = new QueueNode(studentName);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    public String allocateBook() {
        if (front == null) {
            return null;
        }
        String name = front.studentName;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return name;
    }

    public void displayWaitlist() {
        if (front == null) {
            System.out.println("Current Waitlist: Waitlist is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("Current Waitlist: ");
        QueueNode temp = front;
        while (temp != null) {
            sb.append(temp.studentName);
            if (temp.next != null) {
                sb.append(" -> ");
            }
            temp = temp.next;
        }
        System.out.println(sb);
    }
}

public class SmartLibraryManagementSystem {

    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                BookNode duplicate = current.next;
                current.next = duplicate.next;
                duplicate.next = null;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }
        int match = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            match = 1;
        }
        return match + searchByTitleRecursive(head.next, query);
    }

    static void printCatalog(BookNode head) {
        StringBuilder sb = new StringBuilder();
        BookNode temp = head;
        while (temp != null) {
            sb.append(temp.data).append(" -> ");
            temp = temp.next;
        }
        sb.append("null");
        System.out.println(sb);
    }

    static BookNode buildCatalog(Book[] books) {
        BookNode head = null;
        BookNode tail = null;
        for (Book b : books) {
            BookNode node = new BookNode(b);
            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }
        return head;
    }

    public static void main(String[] args) {
        Book b101 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b101dup = new Book(101, "Data Structures", "Mark", 400.0);
        Book b102 = new Book(102, "Java Basics", "James", 300.0);
        Book b103 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b104 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b105 = new Book(105, "Computer Networks", "Andrew", 700.0);

        System.out.println("===== TASK 1: Remove Duplicates (Singly Linked List) =====");
        BookNode head = buildCatalog(new Book[]{b101, b101dup, b102, b103, b104, b105});
        head = removeDuplicates(head);
        System.out.println("Unique Catalog:");
        printCatalog(head);

        System.out.println("\n===== TASK 2: Recursive Partial Title Search =====");
        String query = "data";
        System.out.println("Recursive Search Results for '" + query + "':");
        int total = searchByTitleRecursive(head, query);
        System.out.println("Total Matches Found: " + total);

        System.out.println("\n===== TASK 3: Browsing History (Doubly Linked List) =====");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b101);
        history.addHistory(b102);
        history.addHistory(b104);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        System.out.println("\n===== TASK 4: Book Return Drop-Box (Stack) =====");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b101);
        dropBox.returnBook(b103);
        dropBox.returnBook(b105);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());

        System.out.println("\n===== TASK 5: Reservation Waitlist (Queue) =====");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
