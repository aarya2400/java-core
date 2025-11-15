package CollectionFramework;
import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        // to add ele in queue
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);

        System.out.println(queue);
        // to remove ele
        System.out.println(queue.poll());
        System.out.println(queue);

        System.out.println(queue.poll());
        System.out.println(queue);

        System.out.println(queue.poll());
        System.out.println(queue);

        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        // peek - first ele in queue , just retrieve not remove
        System.out.println(queue.peek());
        // to remove ele
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
       // System.out.println(queue.remove());
    }

}
