import SulthanLibrary.queue.EmptyQueueException;
import SulthanLibrary.queue.SulthanQueue;

public class MainQueue {
    public static void main(String[] args) {
        SulthanQueue<String> queue = new SulthanQueue<>();

        System.out.println("Initially empty   : " + queue.isEmpty());

        queue.add("First");
        queue.add("Second");
        queue.add("Third");

        System.out.println("Queue content     : " + queue);
        System.out.println("Size              : " + queue.size());
        System.out.println("Front element     : " + queue.getFront());

        System.out.println("Removed           : " + queue.remove());
        System.out.println("After remove      : " + queue + ", size=" + queue.size());

        queue.clear();
        System.out.println("After clear       : " + queue + ", empty=" + queue.isEmpty());

        queue.add("Restart");
        System.out.println("Reused queue      : " + queue + ", front=" + queue.getFront());
        queue.remove();

        try {
            queue.remove();
        } catch (EmptyQueueException e) {
            System.out.println("Expected exception: " + e.getMessage());
        }

        SulthanQueue<Integer> numbers = new SulthanQueue<>();
        numbers.add(100);
        numbers.add(200);
        System.out.println("Integer queue     : " + numbers + ", remove=" + numbers.remove());
    }
}
