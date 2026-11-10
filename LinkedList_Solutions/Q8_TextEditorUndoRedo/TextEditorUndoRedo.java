import java.util.Scanner;

public class TextEditorUndoRedo {

    static final int MAX_HISTORY = 10;

    static class TextState {
        String content;
        TextState next, prev;
        TextState(String content) { this.content = content; }
    }

    static class TextHistory {
        private TextState head, tail, current;
        private int size;
        private final int limit;

        TextHistory(int limit) {
            this.limit = limit;
            addState("");
        }

        void addState(String content) {
            TextState n = new TextState(content);
            if (head == null) {
                head = tail = current = n;
                size = 1;
                return;
            }

            TextState t = current.next;
            while (t != null) { size--; TextState nx = t.next; t.prev = t.next = null; t = nx; }
            current.next = null;
            tail = current;

            tail.next = n;
            n.prev = tail;
            tail = n;
            current = n;
            size++;

            while (size > limit) {
                TextState old = head;
                head = head.next;
                head.prev = null;
                old.next = null;
                size--;
            }
        }

        boolean undo() {
            if (current.prev == null) return false;
            current = current.prev;
            return true;
        }

        boolean redo() {
            if (current.next == null) return false;
            current = current.next;
            return true;
        }

        String getCurrentText() { return current.content; }

        void showHistory() {
            System.out.println("---- History (" + size + "/" + limit + " states) ----");
            int i = 1;
            for (TextState t = head; t != null; t = t.next, i++) {
                System.out.println(i + ". \"" + t.content + "\"" + (t == current ? "   <-- current" : ""));
            }
        }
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
        TextHistory editor = new TextHistory(MAX_HISTORY);
        int choice;
        do {
            System.out.println("\n===== TEXT EDITOR (UNDO / REDO) =====");
            System.out.println("1. Type text (append)");
            System.out.println("2. Delete last word");
            System.out.println("3. Clear all text");
            System.out.println("4. Undo");
            System.out.println("5. Redo");
            System.out.println("6. Display current text");
            System.out.println("7. Show history");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    System.out.print("Type: ");
                    String typed = sc.nextLine();
                    String cur = editor.getCurrentText();
                    editor.addState(cur.isEmpty() ? typed : cur + " " + typed);
                    break;
                }
                case 2: {
                    String cur = editor.getCurrentText().trim();
                    if (cur.isEmpty()) { System.out.println("Nothing to delete."); break; }
                    int idx = cur.lastIndexOf(' ');
                    editor.addState(idx == -1 ? "" : cur.substring(0, idx));
                    break;
                }
                case 3: editor.addState(""); break;
                case 4: System.out.println(editor.undo() ? "Undo done." : "Nothing to undo."); break;
                case 5: System.out.println(editor.redo() ? "Redo done." : "Nothing to redo."); break;
                case 6: System.out.println("Current text: \"" + editor.getCurrentText() + "\""); break;
                case 7: editor.showHistory(); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
