import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ProducerConsumerBlockingQueue {

    static final int END_SIGNAL = -1;

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(3);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 6; i++) {
                    queue.put(i);
                    System.out.println("Produced: " + i);
                }
                queue.put(END_SIGNAL);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    int item = queue.take();
                    if (item == END_SIGNAL) {
                        break;
                    }
                    System.out.println("   Consumed: " + item);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        ConcurrentLinkedQueue<Integer> shared = new ConcurrentLinkedQueue<>();
        Runnable adder = () -> {
            for (int i = 0; i < 1000; i++) {
                shared.offer(i);
            }
        };
        Thread a = new Thread(adder);
        Thread b = new Thread(adder);
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("\nConcurrentLinkedQueue size after 2 threads added 1000 each: " + shared.size());
    }
}
