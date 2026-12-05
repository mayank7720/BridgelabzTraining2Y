import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueues {
    private Queue<Integer> queue = new LinkedList<>();

    // Push operation: O(n)
    public void push(int x) {
        int size = queue.size();
        queue.offer(x);
        // Rotate previous elements behind the newly added element
        for (int i = 0; i < size; i++) {
            queue.offer(queue.poll());
        }
    }

    // Pop operation: O(1)
    public int pop() {
        if (queue.isEmpty()) throw new RuntimeException("Stack is empty");
        return queue.poll();
    }

    public int top() {
        if (queue.isEmpty()) throw new RuntimeException("Stack is empty");
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public static void main(String[] args) {
        StackUsingQueues stack = new StackUsingQueues();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Popped: " + stack.pop()); // 30
        System.out.println("Top element: " + stack.top()); // 20
        System.out.println("Popped: " + stack.pop()); // 20
    }
}