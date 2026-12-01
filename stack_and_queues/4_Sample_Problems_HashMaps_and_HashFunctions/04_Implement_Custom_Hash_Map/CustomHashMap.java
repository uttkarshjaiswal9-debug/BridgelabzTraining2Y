import java.util.Scanner;

public class CustomHashMap {

    static class MyHashMap<K, V> {

        private static class Node<K, V> {
            final K key;
            V value;
            Node<K, V> next;

            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private static final int DEFAULT_CAPACITY = 8;
        private static final double LOAD_FACTOR = 0.75;

        private Node<K, V>[] buckets;
        private int size;

        @SuppressWarnings("unchecked")
        MyHashMap() {
            buckets = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        }

        private int hash(K key) {
            return key == null ? 0 : (key.hashCode() & 0x7fffffff) % buckets.length;
        }

        void put(K key, V value) {
            int index = hash(key);
            Node<K, V> temp = buckets[index];
            while (temp != null) {
                if (equalKeys(temp.key, key)) {
                    temp.value = value;
                    return;
                }
                temp = temp.next;
            }
            Node<K, V> node = new Node<>(key, value);
            node.next = buckets[index];
            buckets[index] = node;
            size++;

            if ((double) size / buckets.length > LOAD_FACTOR) {
                resize();
            }
        }

        V get(K key) {
            Node<K, V> temp = buckets[hash(key)];
            while (temp != null) {
                if (equalKeys(temp.key, key)) {
                    return temp.value;
                }
                temp = temp.next;
            }
            return null;
        }

        boolean containsKey(K key) {
            Node<K, V> temp = buckets[hash(key)];
            while (temp != null) {
                if (equalKeys(temp.key, key)) {
                    return true;
                }
                temp = temp.next;
            }
            return false;
        }

        boolean remove(K key) {
            int index = hash(key);
            Node<K, V> temp = buckets[index];
            Node<K, V> prev = null;
            while (temp != null) {
                if (equalKeys(temp.key, key)) {
                    if (prev == null) {
                        buckets[index] = temp.next;
                    } else {
                        prev.next = temp.next;
                    }
                    temp.next = null;
                    size--;
                    return true;
                }
                prev = temp;
                temp = temp.next;
            }
            return false;
        }

        int size() {
            return size;
        }

        boolean isEmpty() {
            return size == 0;
        }

        @SuppressWarnings("unchecked")
        private void resize() {
            Node<K, V>[] old = buckets;
            buckets = (Node<K, V>[]) new Node[old.length * 2];
            size = 0;
            for (Node<K, V> head : old) {
                Node<K, V> temp = head;
                while (temp != null) {
                    put(temp.key, temp.value);
                    temp = temp.next;
                }
            }
        }

        private boolean equalKeys(K a, K b) {
            return a == null ? b == null : a.equals(b);
        }

        void display() {
            if (isEmpty()) {
                System.out.println("HashMap is empty.");
                return;
            }
            System.out.println("---- HashMap (size=" + size + ", buckets=" + buckets.length + ") ----");
            for (int i = 0; i < buckets.length; i++) {
                StringBuilder sb = new StringBuilder("Bucket " + i + ": ");
                Node<K, V> temp = buckets[i];
                if (temp == null) {
                    sb.append("empty");
                }
                while (temp != null) {
                    sb.append("[").append(temp.key).append(" = ").append(temp.value).append("]");
                    if (temp.next != null) {
                        sb.append(" -> ");
                    }
                    temp = temp.next;
                }
                System.out.println(sb);
            }
        }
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

    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        int choice;
        do {
            System.out.println("\n===== CUSTOM HASH MAP =====");
            System.out.println("1. Insert / Update (key, value)");
            System.out.println("2. Retrieve value by key");
            System.out.println("3. Delete by key");
            System.out.println("4. Check if key exists");
            System.out.println("5. Display all buckets");
            System.out.println("6. Size");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    String key = readString("Enter key: ");
                    int value = readInt("Enter value: ");
                    map.put(key, value);
                    System.out.println("Stored.");
                    break;
                }
                case 2: {
                    String key = readString("Enter key: ");
                    Integer value = map.get(key);
                    System.out.println(value != null ? "Value: " + value : "Key not found.");
                    break;
                }
                case 3:
                    System.out.println(map.remove(readString("Enter key: ")) ? "Deleted." : "Key not found.");
                    break;
                case 4:
                    System.out.println(map.containsKey(readString("Enter key: ")) ? "Key exists." : "Key does not exist.");
                    break;
                case 5:
                    map.display();
                    break;
                case 6:
                    System.out.println("Size: " + map.size());
                    break;
                case 0:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
