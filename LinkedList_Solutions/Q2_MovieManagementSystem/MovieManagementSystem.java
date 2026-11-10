import java.util.Scanner;

public class MovieManagementSystem {

    static class Movie {
        String title;
        String director;
        int year;
        double rating;
        Movie next, prev;

        Movie(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }

        @Override
        public String toString() {
            return String.format("Title: %-20s | Director: %-18s | Year: %d | Rating: %.1f",
                    title, director, year, rating);
        }
    }

    static class MovieList {
        private Movie head, tail;
        private int size;

        boolean isEmpty() { return head == null; }

        Movie findByTitle(String title) {
            Movie t = head;
            while (t != null) {
                if (t.title.equalsIgnoreCase(title)) return t;
                t = t.next;
            }
            return null;
        }

        void addAtBeginning(Movie m) {
            if (isEmpty()) {
                head = tail = m;
            } else {
                m.next = head;
                head.prev = m;
                head = m;
            }
            size++;
        }

        void addAtEnd(Movie m) {
            if (isEmpty()) {
                head = tail = m;
            } else {
                tail.next = m;
                m.prev = tail;
                tail = m;
            }
            size++;
        }

        boolean addAtPosition(Movie m, int pos) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { addAtBeginning(m); return true; }
            if (pos == size + 1) { addAtEnd(m); return true; }
            Movie t = head;
            for (int i = 1; i < pos - 1; i++) t = t.next;
            m.next = t.next;
            m.prev = t;
            t.next.prev = m;
            t.next = m;
            size++;
            return true;
        }

        boolean removeByTitle(String title) {
            Movie t = findByTitle(title);
            if (t == null) return false;
            if (t == head && t == tail) {
                head = tail = null;
            } else if (t == head) {
                head = head.next;
                head.prev = null;
            } else if (t == tail) {
                tail = tail.prev;
                tail.next = null;
            } else {
                t.prev.next = t.next;
                t.next.prev = t.prev;
            }
            t.next = t.prev = null;
            size--;
            return true;
        }

        void searchByDirector(String director) {
            boolean found = false;
            for (Movie t = head; t != null; t = t.next) {
                if (t.director.equalsIgnoreCase(director)) {
                    System.out.println(t);
                    found = true;
                }
            }
            if (!found) System.out.println("No movie found for director: " + director);
        }

        void searchByRating(double rating) {
            boolean found = false;
            for (Movie t = head; t != null; t = t.next) {
                if (t.rating == rating) {
                    System.out.println(t);
                    found = true;
                }
            }
            if (!found) System.out.println("No movie found with rating: " + rating);
        }

        void displayForward() {
            if (isEmpty()) { System.out.println("No movies in the list."); return; }
            System.out.println("---- Movies (Forward) ----");
            for (Movie t = head; t != null; t = t.next) System.out.println(t);
        }

        void displayReverse() {
            if (isEmpty()) { System.out.println("No movies in the list."); return; }
            System.out.println("---- Movies (Reverse) ----");
            for (Movie t = tail; t != null; t = t.prev) System.out.println(t);
        }

        boolean updateRating(String title, double newRating) {
            Movie m = findByTitle(title);
            if (m == null) return false;
            m.rating = newRating;
            return true;
        }

        int getSize() { return size; }
    }

    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Invalid number, try again."); }
        }
    }

    static double readDouble(String msg) {
        while (true) {
            System.out.print(msg);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Invalid number, try again."); }
        }
    }

    static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Movie readMovie(MovieList list) {
        String title = readString("Enter Movie Title: ");
        if (list.findByTitle(title) != null) {
            System.out.println("Movie already exists!");
            return null;
        }
        String director = readString("Enter Director: ");
        int year = readInt("Enter Year of Release: ");
        double rating = readDouble("Enter Rating (0-10): ");
        return new Movie(title, director, year, rating);
    }

    public static void main(String[] args) {
        MovieList list = new MovieList();
        int choice;
        do {
            System.out.println("\n===== MOVIE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove by Movie Title");
            System.out.println("5. Search by Director");
            System.out.println("6. Search by Rating");
            System.out.println("7. Display Forward");
            System.out.println("8. Display Reverse");
            System.out.println("9. Update Rating by Title");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: { Movie m = readMovie(list); if (m != null) { list.addAtBeginning(m); System.out.println("Added."); } break; }
                case 2: { Movie m = readMovie(list); if (m != null) { list.addAtEnd(m); System.out.println("Added."); } break; }
                case 3: {
                    int pos = readInt("Enter position (1 to " + (list.getSize() + 1) + "): ");
                    Movie m = readMovie(list);
                    if (m != null) System.out.println(list.addAtPosition(m, pos) ? "Added." : "Invalid position!");
                    break;
                }
                case 4: System.out.println(list.removeByTitle(readString("Enter Title to remove: ")) ? "Removed." : "Movie not found."); break;
                case 5: list.searchByDirector(readString("Enter Director: ")); break;
                case 6: list.searchByRating(readDouble("Enter Rating: ")); break;
                case 7: list.displayForward(); break;
                case 8: list.displayReverse(); break;
                case 9: {
                    String t = readString("Enter Movie Title: ");
                    double r = readDouble("Enter new Rating: ");
                    System.out.println(list.updateRating(t, r) ? "Rating updated." : "Movie not found.");
                    break;
                }
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
