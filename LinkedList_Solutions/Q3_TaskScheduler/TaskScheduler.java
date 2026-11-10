import java.util.Scanner;

public class TaskScheduler {

    static class Task {
        int taskId;
        String taskName;
        int priority;
        String dueDate;
        Task next;

        Task(int taskId, String taskName, int priority, String dueDate) {
            this.taskId = taskId;
            this.taskName = taskName;
            this.priority = priority;
            this.dueDate = dueDate;
        }

        @Override
        public String toString() {
            return String.format("Task ID: %-4d | Name: %-18s | Priority: %-2d | Due: %s",
                    taskId, taskName, priority, dueDate);
        }
    }

    static class TaskCircularList {
        private Task head, tail, current;
        private int size;

        boolean isEmpty() { return head == null; }

        boolean exists(int id) {
            if (isEmpty()) return false;
            Task t = head;
            do {
                if (t.taskId == id) return true;
                t = t.next;
            } while (t != head);
            return false;
        }

        void addAtBeginning(Task n) {
            if (isEmpty()) {
                head = tail = current = n;
                n.next = n;
            } else {
                n.next = head;
                tail.next = n;
                head = n;
            }
            size++;
        }

        void addAtEnd(Task n) {
            if (isEmpty()) {
                addAtBeginning(n);
                return;
            }
            tail.next = n;
            n.next = head;
            tail = n;
            size++;
        }

        boolean addAtPosition(Task n, int pos) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { addAtBeginning(n); return true; }
            if (pos == size + 1) { addAtEnd(n); return true; }
            Task t = head;
            for (int i = 1; i < pos - 1; i++) t = t.next;
            n.next = t.next;
            t.next = n;
            size++;
            return true;
        }

        boolean removeById(int id) {
            if (isEmpty()) return false;
            Task prev = tail, cur = head;
            do {
                if (cur.taskId == id) break;
                prev = cur;
                cur = cur.next;
            } while (cur != head);
            if (cur.taskId != id) return false;

            if (size == 1) {
                head = tail = current = null;
            } else {
                prev.next = cur.next;
                if (cur == head) head = cur.next;
                if (cur == tail) tail = prev;
                if (cur == current) current = cur.next;
            }
            cur.next = null;
            size--;
            return true;
        }

        void viewCurrentAndMoveNext() {
            if (isEmpty()) { System.out.println("No tasks available."); return; }
            System.out.println("Current Task : " + current);
            current = current.next;
            System.out.println("Next Task    : " + current);
        }

        void displayAll() {
            if (isEmpty()) { System.out.println("No tasks available."); return; }
            System.out.println("---- Tasks (" + size + ") ----");
            Task t = head;
            do {
                System.out.println(t);
                t = t.next;
            } while (t != head);
        }

        void searchByPriority(int priority) {
            if (isEmpty()) { System.out.println("No tasks available."); return; }
            boolean found = false;
            Task t = head;
            do {
                if (t.priority == priority) { System.out.println(t); found = true; }
                t = t.next;
            } while (t != head);
            if (!found) System.out.println("No task with priority " + priority);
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

    static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Task readTask(TaskCircularList list) {
        int id = readInt("Enter Task ID: ");
        if (list.exists(id)) { System.out.println("Task ID already exists!"); return null; }
        String name = readString("Enter Task Name: ");
        int pr = readInt("Enter Priority (1 = highest): ");
        String due = readString("Enter Due Date (dd-mm-yyyy): ");
        return new Task(id, name, pr, due);
    }

    public static void main(String[] args) {
        TaskCircularList list = new TaskCircularList();
        int choice;
        do {
            System.out.println("\n===== TASK SCHEDULER (Circular List) =====");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove by Task ID");
            System.out.println("5. View Current Task & Move to Next");
            System.out.println("6. Display All Tasks");
            System.out.println("7. Search by Priority");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: { Task t = readTask(list); if (t != null) { list.addAtBeginning(t); System.out.println("Added."); } break; }
                case 2: { Task t = readTask(list); if (t != null) { list.addAtEnd(t); System.out.println("Added."); } break; }
                case 3: {
                    int pos = readInt("Enter position (1 to " + (list.getSize() + 1) + "): ");
                    Task t = readTask(list);
                    if (t != null) System.out.println(list.addAtPosition(t, pos) ? "Added." : "Invalid position!");
                    break;
                }
                case 4: System.out.println(list.removeById(readInt("Enter Task ID: ")) ? "Task removed." : "Task not found."); break;
                case 5: list.viewCurrentAndMoveNext(); break;
                case 6: list.displayAll(); break;
                case 7: list.searchByPriority(readInt("Enter Priority: ")); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
