import java.util.Scanner;

public class SocialMediaFriendConnections {

    static class FriendNode {
        int friendId;
        FriendNode next;
        FriendNode(int friendId) { this.friendId = friendId; }
    }

    static class User {
        int userId;
        String name;
        int age;
        FriendNode friends;
        int friendCount;
        User next;

        User(int userId, String name, int age) {
            this.userId = userId;
            this.name = name;
            this.age = age;
        }

        boolean hasFriend(int id) {
            for (FriendNode f = friends; f != null; f = f.next)
                if (f.friendId == id) return true;
            return false;
        }

        void addFriend(int id) {
            FriendNode n = new FriendNode(id);
            n.next = friends;
            friends = n;
            friendCount++;
        }

        boolean removeFriend(int id) {
            if (friends == null) return false;
            if (friends.friendId == id) {
                friends = friends.next;
                friendCount--;
                return true;
            }
            FriendNode t = friends;
            while (t.next != null && t.next.friendId != id) t = t.next;
            if (t.next == null) return false;
            t.next = t.next.next;
            friendCount--;
            return true;
        }

        @Override
        public String toString() {
            return String.format("User ID: %-4d | Name: %-14s | Age: %-3d | Friends: %d",
                    userId, name, age, friendCount);
        }
    }

    static class SocialNetwork {
        private User head;

        User findById(int id) {
            for (User u = head; u != null; u = u.next)
                if (u.userId == id) return u;
            return null;
        }

        void addUser(User u) {
            if (head == null) head = u;
            else {
                User t = head;
                while (t.next != null) t = t.next;
                t.next = u;
            }
        }

        boolean addConnection(int a, int b) {
            User ua = findById(a), ub = findById(b);
            if (ua == null || ub == null) { System.out.println("One or both users not found."); return false; }
            if (a == b) { System.out.println("A user cannot be friend with themselves."); return false; }
            if (ua.hasFriend(b)) { System.out.println("They are already friends."); return false; }
            ua.addFriend(b);
            ub.addFriend(a);
            return true;
        }

        boolean removeConnection(int a, int b) {
            User ua = findById(a), ub = findById(b);
            if (ua == null || ub == null) { System.out.println("One or both users not found."); return false; }
            boolean r1 = ua.removeFriend(b);
            boolean r2 = ub.removeFriend(a);
            return r1 && r2;
        }

        void mutualFriends(int a, int b) {
            User ua = findById(a), ub = findById(b);
            if (ua == null || ub == null) { System.out.println("One or both users not found."); return; }
            boolean found = false;
            System.out.println("Mutual friends of " + ua.name + " and " + ub.name + ":");
            for (FriendNode f = ua.friends; f != null; f = f.next) {
                if (ub.hasFriend(f.friendId)) {
                    User m = findById(f.friendId);
                    System.out.println("  - " + (m != null ? m.name : "?") + " (ID " + f.friendId + ")");
                    found = true;
                }
            }
            if (!found) System.out.println("  None");
        }

        void displayFriends(int id) {
            User u = findById(id);
            if (u == null) { System.out.println("User not found."); return; }
            if (u.friends == null) { System.out.println(u.name + " has no friends yet."); return; }
            System.out.println("Friends of " + u.name + ":");
            for (FriendNode f = u.friends; f != null; f = f.next) {
                User fr = findById(f.friendId);
                System.out.println("  - " + (fr != null ? fr.name : "?") + " (ID " + f.friendId + ")");
            }
        }

        void searchByName(String name) {
            boolean found = false;
            for (User u = head; u != null; u = u.next)
                if (u.name.equalsIgnoreCase(name)) { System.out.println(u); found = true; }
            if (!found) System.out.println("No user found with name: " + name);
        }

        void countFriendsOfAll() {
            if (head == null) { System.out.println("No users."); return; }
            System.out.println("---- Friend Count ----");
            for (User u = head; u != null; u = u.next)
                System.out.println(u.name + " (ID " + u.userId + ") -> " + u.friendCount + " friend(s)");
        }

        void displayUsers() {
            if (head == null) { System.out.println("No users."); return; }
            for (User u = head; u != null; u = u.next) System.out.println(u);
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

    static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        SocialNetwork net = new SocialNetwork();
        int choice;
        do {
            System.out.println("\n===== SOCIAL MEDIA FRIEND CONNECTIONS =====");
            System.out.println("1. Add User");
            System.out.println("2. Add Friend Connection");
            System.out.println("3. Remove Friend Connection");
            System.out.println("4. Find Mutual Friends");
            System.out.println("5. Display Friends of a User");
            System.out.println("6. Search User by Name");
            System.out.println("7. Search User by User ID");
            System.out.println("8. Count Friends of Each User");
            System.out.println("9. Display All Users");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    int id = readInt("Enter User ID: ");
                    if (net.findById(id) != null) { System.out.println("User ID already exists!"); break; }
                    String name = readString("Enter Name: ");
                    int age = readInt("Enter Age: ");
                    net.addUser(new User(id, name, age));
                    System.out.println("User added.");
                    break;
                }
                case 2: {
                    int a = readInt("Enter first User ID: ");
                    int b = readInt("Enter second User ID: ");
                    if (net.addConnection(a, b)) System.out.println("Friend connection added.");
                    break;
                }
                case 3: {
                    int a = readInt("Enter first User ID: ");
                    int b = readInt("Enter second User ID: ");
                    System.out.println(net.removeConnection(a, b) ? "Connection removed." : "Connection could not be removed.");
                    break;
                }
                case 4: {
                    int a = readInt("Enter first User ID: ");
                    int b = readInt("Enter second User ID: ");
                    net.mutualFriends(a, b);
                    break;
                }
                case 5: net.displayFriends(readInt("Enter User ID: ")); break;
                case 6: net.searchByName(readString("Enter Name: ")); break;
                case 7: {
                    User u = net.findById(readInt("Enter User ID: "));
                    System.out.println(u != null ? u.toString() : "User not found.");
                    break;
                }
                case 8: net.countFriendsOfAll(); break;
                case 9: net.displayUsers(); break;
                case 0: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
