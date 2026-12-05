import java.util.LinkedList;
import java.util.Queue;

public class SortQueueRecursion {
    public static void sortQueue(Queue<Integer> queue) {
        if (!queue.isEmpty()) {
            int temp = queue.poll();
            sortQueue(queue);
            insertSorted(queue, temp, queue.size());
        }
    }

    private static void insertSorted(Queue<Integer> queue, int element, int size) {
        // If queue is empty or all existing elements have been checked
        if (queue.isEmpty() || size == 0) {
            queue.offer(element);
            return;
        }

        // If current front is greater than or equal to element, place element here and rotate rest
        if (element <= queue.peek()) {
            queue.offer(element);
            rotateQueue(queue, size);
            return;
        }

        // Otherwise, move front element to the back and recurse
        queue.offer(queue.poll());
        insertSorted(queue, element, size - 1);
    }

    private static void rotateQueue(Queue<Integer> queue, int count) {
        for (int i = 0; i < count; i++) {
            queue.offer(queue.poll());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(34);
        queue.offer(3);
        queue.offer(31);
        queue.offer(98);
        queue.offer(92);

        System.out.println("Original Queue: " + queue);
        sortQueue(queue);
        System.out.println("Sorted Queue (Ascending): " + queue);
    }
}