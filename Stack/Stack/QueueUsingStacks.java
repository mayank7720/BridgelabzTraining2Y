import java.util.Stack;
public class QueueUsingStacks {
    private Stack<Integer> inStack = new Stack<>();
    private Stack<Integer> outStack = new Stack<>();

    public void enqueue(int x) {
        inStack.push(x);
    }

    public int dequeue() {
        shiftStacks();
        if (outStack.isEmpty()) throw new RuntimeException("Queue is empty");
        return outStack.pop();
    }

    public int peek() {
        shiftStacks();
        if (outStack.isEmpty()) throw new RuntimeException("Queue is empty");
        return outStack.peek();
    }

    private void shiftStacks() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks queue = new QueueUsingStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Dequeued: " + queue.dequeue()); // 10
        System.out.println("Front element: " + queue.peek()); // 20
        System.out.println("Dequeued: " + queue.dequeue()); // 20
    }
}