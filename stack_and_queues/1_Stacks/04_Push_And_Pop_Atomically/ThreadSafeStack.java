import java.util.concurrent.ConcurrentLinkedDeque;

public class ThreadSafeStack {

    public static void main(String[] args) throws InterruptedException {
        ConcurrentLinkedDeque<Integer> stack = new ConcurrentLinkedDeque<>();

        Runnable pusher = () -> {
            for (int i = 0; i < 1000; i++) {
                stack.push(i);
            }
        };

        Thread t1 = new Thread(pusher);
        Thread t2 = new Thread(pusher);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Size after 2 threads pushed 1000 each: " + stack.size());

        Runnable popper = () -> {
            for (int i = 0; i < 1000; i++) {
                stack.pollFirst();
            }
        };

        Thread t3 = new Thread(popper);
        Thread t4 = new Thread(popper);
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println("Size after 2 threads popped 1000 each: " + stack.size());
    }
}
