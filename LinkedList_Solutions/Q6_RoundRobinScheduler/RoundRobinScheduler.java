import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RoundRobinScheduler {

    static class Process {
        int processId;
        int burstTime;
        int remainingTime;
        int priority;
        int completionTime;
        Process next;

        Process(int processId, int burstTime, int priority) {
            this.processId = processId;
            this.burstTime = burstTime;
            this.remainingTime = burstTime;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return "P" + processId + "(remaining=" + remainingTime + ", priority=" + priority + ")";
        }
    }

    static class ProcessQueue {
        private Process head, tail;
        private int size;

        boolean isEmpty() { return head == null; }

        boolean exists(int pid) {
            if (isEmpty()) return false;
            Process t = head;
            do {
                if (t.processId == pid) return true;
                t = t.next;
            } while (t != head);
            return false;
        }

        void addAtEnd(Process p) {
            if (isEmpty()) {
                head = tail = p;
                p.next = p;
            } else {
                tail.next = p;
                p.next = head;
                tail = p;
            }
            size++;
        }

        private void unlink(Process prev, Process cur) {
            if (size == 1) {
                head = tail = null;
            } else {
                prev.next = cur.next;
                if (cur == head) head = cur.next;
                if (cur == tail) tail = prev;
            }
            size--;
        }

        boolean removeByPid(int pid) {
            if (isEmpty()) return false;
            Process prev = tail, cur = head;
            do {
                if (cur.processId == pid) {
                    unlink(prev, cur);
                    return true;
                }
                prev = cur;
                cur = cur.next;
            } while (cur != head);
            return false;
        }

        void display() {
            if (isEmpty()) { System.out.println("Queue: [empty]"); return; }
            StringBuilder sb = new StringBuilder("Queue: ");
            Process t = head;
            do {
                sb.append(t).append(" -> ");
                t = t.next;
            } while (t != head);
            sb.append("(back to head)");
            System.out.println(sb);
        }

        void simulate(int quantum) {
            if (isEmpty()) { System.out.println("No processes to schedule."); return; }

            List<Process> finished = new ArrayList<>();
            int time = 0, round = 1;
            Process prev = tail, cur = head;

            while (size > 0) {
                int count = size;
                System.out.println("\n--- Round " + round + " ---");
                for (int i = 0; i < count; i++) {
                    int run = Math.min(quantum, cur.remainingTime);
                    System.out.printf("Time %2d -> %2d : P%d executes for %d unit(s)%n",
                            time, time + run, cur.processId, run);
                    time += run;
                    cur.remainingTime -= run;

                    if (cur.remainingTime == 0) {
                        cur.completionTime = time;
                        System.out.println("             P" + cur.processId + " finished at time " + time);
                        finished.add(cur);
                        Process nxt = cur.next;
                        unlink(prev, cur);
                        cur = nxt;
                    } else {
                        prev = cur;
                        cur = cur.next;
                    }
                }
                display();
                round++;
            }
            printStatistics(finished);
        }

        private void printStatistics(List<Process> finished) {
            double totalWT = 0, totalTAT = 0;
            System.out.println("\n===== RESULT TABLE =====");
            System.out.printf("%-5s %-7s %-10s %-11s %-12s%n", "PID", "Burst", "Completion", "Turnaround", "Waiting");
            for (Process p : finished) {
                int tat = p.completionTime;
                int wt = tat - p.burstTime;
                totalTAT += tat;
                totalWT += wt;
                System.out.printf("P%-4d %-7d %-10d %-11d %-12d%n",
                        p.processId, p.burstTime, p.completionTime, tat, wt);
            }
            System.out.printf("Average Waiting Time     = %.2f%n", totalWT / finished.size());
            System.out.printf("Average Turn-Around Time = %.2f%n", totalTAT / finished.size());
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

    public static void main(String[] args) {
        ProcessQueue queue = new ProcessQueue();
        int choice;
        do {
            System.out.println("\n===== ROUND ROBIN SCHEDULER =====");
            System.out.println("1. Add Process (at end)");
            System.out.println("2. Remove Process by Process ID");
            System.out.println("3. Display Process Queue");
            System.out.println("4. Simulate Round Robin (consumes the queue)");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    int pid = readInt("Enter Process ID: ");
                    if (queue.exists(pid)) { System.out.println("Process ID already exists!"); break; }
                    int bt = readInt("Enter Burst Time: ");
                    int pr = readInt("Enter Priority: ");
                    if (bt <= 0) { System.out.println("Burst time must be positive!"); break; }
                    queue.addAtEnd(new Process(pid, bt, pr));
                    System.out.println("Process added.");
                    break;
                }
                case 2:
                    System.out.println(queue.removeByPid(readInt("Enter Process ID: ")) ? "Process removed." : "Process not found.");
                    break;
                case 3: queue.display(); break;
                case 4: {
                    int q = readInt("Enter Time Quantum: ");
                    if (q <= 0) { System.out.println("Quantum must be positive!"); break; }
                    queue.simulate(q);
                    break;
                }
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
