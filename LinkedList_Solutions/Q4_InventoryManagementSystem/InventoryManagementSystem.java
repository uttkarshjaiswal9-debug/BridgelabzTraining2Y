import java.util.Comparator;
import java.util.Scanner;

public class InventoryManagementSystem {

    static class Item {
        String itemName;
        int itemId;
        int quantity;
        double price;
        Item next;

        Item(String itemName, int itemId, int quantity, double price) {
            this.itemName = itemName;
            this.itemId = itemId;
            this.quantity = quantity;
            this.price = price;
        }

        @Override
        public String toString() {
            return String.format("ID: %-5d | Name: %-15s | Qty: %-5d | Price: %-10.2f | Value: %.2f",
                    itemId, itemName, quantity, price, price * quantity);
        }
    }

    static class InventoryList {
        private Item head;
        private int size;

        boolean isEmpty() { return head == null; }

        Item findById(int id) {
            for (Item t = head; t != null; t = t.next)
                if (t.itemId == id) return t;
            return null;
        }

        void addAtBeginning(Item n) { n.next = head; head = n; size++; }

        void addAtEnd(Item n) {
            if (isEmpty()) head = n;
            else {
                Item t = head;
                while (t.next != null) t = t.next;
                t.next = n;
            }
            size++;
        }

        boolean addAtPosition(Item n, int pos) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { addAtBeginning(n); return true; }
            Item t = head;
            for (int i = 1; i < pos - 1; i++) t = t.next;
            n.next = t.next;
            t.next = n;
            size++;
            return true;
        }

        boolean removeById(int id) {
            if (isEmpty()) return false;
            if (head.itemId == id) {
                Item old = head;
                head = head.next;
                old.next = null;
                size--;
                return true;
            }
            Item t = head;
            while (t.next != null && t.next.itemId != id) t = t.next;
            if (t.next == null) return false;
            Item old = t.next;
            t.next = old.next;
            old.next = null;
            size--;
            return true;
        }

        boolean updateQuantity(int id, int newQty) {
            Item i = findById(id);
            if (i == null) return false;
            i.quantity = newQty;
            return true;
        }

        void searchByName(String name) {
            boolean found = false;
            for (Item t = head; t != null; t = t.next) {
                if (t.itemName.equalsIgnoreCase(name)) { System.out.println(t); found = true; }
            }
            if (!found) System.out.println("No item found with name: " + name);
        }

        double totalValue() {
            double total = 0;
            for (Item t = head; t != null; t = t.next) total += t.price * t.quantity;
            return total;
        }

        void display() {
            if (isEmpty()) { System.out.println("Inventory is empty."); return; }
            System.out.println("---- Inventory (" + size + " items) ----");
            for (Item t = head; t != null; t = t.next) System.out.println(t);
        }

        void sort(boolean byName, boolean ascending) {
            Comparator<Item> cmp = byName
                    ? Comparator.comparing((Item i) -> i.itemName.toLowerCase())
                    : Comparator.comparingDouble((Item i) -> i.price);
            if (!ascending) cmp = cmp.reversed();
            head = mergeSort(head, cmp);
        }

        private Item mergeSort(Item h, Comparator<Item> cmp) {
            if (h == null || h.next == null) return h;
            Item mid = getMiddle(h);
            Item right = mid.next;
            mid.next = null;
            Item l = mergeSort(h, cmp);
            Item r = mergeSort(right, cmp);
            return merge(l, r, cmp);
        }

        private Item getMiddle(Item h) {
            Item slow = h, fast = h.next;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }

        private Item merge(Item a, Item b, Comparator<Item> cmp) {
            Item dummy = new Item("", 0, 0, 0);
            Item tail = dummy;
            while (a != null && b != null) {
                if (cmp.compare(a, b) <= 0) { tail.next = a; a = a.next; }
                else { tail.next = b; b = b.next; }
                tail = tail.next;
            }
            tail.next = (a != null) ? a : b;
            return dummy.next;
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

    static Item readItem(InventoryList list) {
        int id = readInt("Enter Item ID: ");
        if (list.findById(id) != null) { System.out.println("Item ID already exists!"); return null; }
        String name = readString("Enter Item Name: ");
        int qty = readInt("Enter Quantity: ");
        double price = readDouble("Enter Price: ");
        return new Item(name, id, qty, price);
    }

    public static void main(String[] args) {
        InventoryList list = new InventoryList();
        int choice;
        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Specific Position");
            System.out.println("4. Remove by Item ID");
            System.out.println("5. Update Quantity by Item ID");
            System.out.println("6. Search by Item ID");
            System.out.println("7. Search by Item Name");
            System.out.println("8. Calculate Total Inventory Value");
            System.out.println("9. Sort Inventory");
            System.out.println("10. Display All Items");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: { Item i = readItem(list); if (i != null) { list.addAtBeginning(i); System.out.println("Added."); } break; }
                case 2: { Item i = readItem(list); if (i != null) { list.addAtEnd(i); System.out.println("Added."); } break; }
                case 3: {
                    int pos = readInt("Enter position (1 to " + (list.getSize() + 1) + "): ");
                    Item i = readItem(list);
                    if (i != null) System.out.println(list.addAtPosition(i, pos) ? "Added." : "Invalid position!");
                    break;
                }
                case 4: System.out.println(list.removeById(readInt("Enter Item ID: ")) ? "Item removed." : "Item not found."); break;
                case 5: {
                    int id = readInt("Enter Item ID: ");
                    int q = readInt("Enter new Quantity: ");
                    System.out.println(list.updateQuantity(id, q) ? "Quantity updated." : "Item not found.");
                    break;
                }
                case 6: {
                    Item i = list.findById(readInt("Enter Item ID: "));
                    System.out.println(i != null ? i.toString() : "Item not found.");
                    break;
                }
                case 7: list.searchByName(readString("Enter Item Name: ")); break;
                case 8: System.out.printf("Total Inventory Value = %.2f%n", list.totalValue()); break;
                case 9: {
                    int by = readInt("Sort by: 1. Item Name  2. Price : ");
                    int ord = readInt("Order  : 1. Ascending  2. Descending : ");
                    if ((by != 1 && by != 2) || (ord != 1 && ord != 2)) { System.out.println("Invalid option!"); break; }
                    list.sort(by == 1, ord == 1);
                    System.out.println("Inventory sorted.");
                    list.display();
                    break;
                }
                case 10: list.display(); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
