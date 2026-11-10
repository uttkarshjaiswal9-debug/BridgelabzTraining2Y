import java.util.Scanner;

public class StudentRecordManagement {

    static class Student {
        int rollNumber;
        String name;
        int age;
        String grade;
        Student next;

        Student(int rollNumber, String name, int age, String grade) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.age = age;
            this.grade = grade;
            this.next = null;
        }

        @Override
        public String toString() {
            return String.format("Roll No: %-5d | Name: %-15s | Age: %-3d | Grade: %s",
                    rollNumber, name, age, grade);
        }
    }

    static class StudentLinkedList {
        private Student head;
        private int size;

        boolean isEmpty() { return head == null; }

        boolean exists(int roll) { return search(roll) != null; }

        void addAtBeginning(Student s) {
            s.next = head;
            head = s;
            size++;
        }

        void addAtEnd(Student s) {
            if (isEmpty()) {
                head = s;
            } else {
                Student temp = head;
                while (temp.next != null) temp = temp.next;
                temp.next = s;
            }
            size++;
        }

        boolean addAtPosition(Student s, int pos) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) {
                addAtBeginning(s);
                return true;
            }
            Student temp = head;
            for (int i = 1; i < pos - 1; i++) temp = temp.next;
            s.next = temp.next;
            temp.next = s;
            size++;
            return true;
        }

        boolean delete(int roll) {
            if (isEmpty()) return false;
            if (head.rollNumber == roll) {
                Student old = head;
                head = head.next;
                old.next = null;
                size--;
                return true;
            }
            Student temp = head;
            while (temp.next != null && temp.next.rollNumber != roll) temp = temp.next;
            if (temp.next == null) return false;
            Student old = temp.next;
            temp.next = old.next;
            old.next = null;
            size--;
            return true;
        }

        Student search(int roll) {
            Student temp = head;
            while (temp != null) {
                if (temp.rollNumber == roll) return temp;
                temp = temp.next;
            }
            return null;
        }

        void display() {
            if (isEmpty()) {
                System.out.println("No student records found.");
                return;
            }
            System.out.println("---- Student Records (" + size + ") ----");
            Student temp = head;
            while (temp != null) {
                System.out.println(temp);
                temp = temp.next;
            }
        }

        boolean updateGrade(int roll, String newGrade) {
            Student s = search(roll);
            if (s == null) return false;
            s.grade = newGrade;
            return true;
        }

        int getSize() { return size; }
    }

    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static Student readStudent(StudentLinkedList list) {
        int roll = readInt("Enter Roll Number: ");
        if (list.exists(roll)) {
            System.out.println("Roll Number already exists!");
            return null;
        }
        String name = readString("Enter Name: ");
        int age = readInt("Enter Age: ");
        String grade = readString("Enter Grade: ");
        return new Student(roll, name, age, grade);
    }

    public static void main(String[] args) {
        StudentLinkedList list = new StudentLinkedList();
        int choice;
        do {
            System.out.println("\n===== STUDENT RECORD MANAGEMENT =====");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Delete by Roll Number");
            System.out.println("5. Search by Roll Number");
            System.out.println("6. Display All Records");
            System.out.println("7. Update Grade");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    Student s = readStudent(list);
                    if (s != null) { list.addAtBeginning(s); System.out.println("Added at beginning."); }
                    break;
                }
                case 2: {
                    Student s = readStudent(list);
                    if (s != null) { list.addAtEnd(s); System.out.println("Added at end."); }
                    break;
                }
                case 3: {
                    int pos = readInt("Enter position (1 to " + (list.getSize() + 1) + "): ");
                    Student s = readStudent(list);
                    if (s != null) {
                        if (list.addAtPosition(s, pos)) System.out.println("Added at position " + pos);
                        else System.out.println("Invalid position!");
                    }
                    break;
                }
                case 4: {
                    int roll = readInt("Enter Roll Number to delete: ");
                    System.out.println(list.delete(roll) ? "Record deleted." : "Record not found / list empty.");
                    break;
                }
                case 5: {
                    int roll = readInt("Enter Roll Number to search: ");
                    Student s = list.search(roll);
                    System.out.println(s != null ? "Found -> " + s : "Record not found.");
                    break;
                }
                case 6:
                    list.display();
                    break;
                case 7: {
                    int roll = readInt("Enter Roll Number: ");
                    String g = readString("Enter new Grade: ");
                    System.out.println(list.updateGrade(roll, g) ? "Grade updated." : "Record not found.");
                    break;
                }
                case 0:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
