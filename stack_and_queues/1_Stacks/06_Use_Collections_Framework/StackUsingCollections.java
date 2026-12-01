import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class StackUsingCollections {

    static void demo(String name, Deque<Integer> stack) {
        System.out.println("--- Stack using " + name + " ---");
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack (top first): " + stack);
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop : " + stack.pop());
        System.out.println("After pop: " + stack);
        System.out.println("Is empty? " + stack.isEmpty());
    }

    public static void main(String[] args) {
        demo("ArrayDeque (Deque)", new ArrayDeque<>());
        System.out.println();
        demo("LinkedList", new LinkedList<>());
    }
}
