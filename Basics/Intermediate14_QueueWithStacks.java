import java.util.ArrayDeque;
import java.util.Deque;

public class Intermediate14_QueueWithStacks {
    private final Deque<Integer> incoming = new ArrayDeque<>();
    private final Deque<Integer> outgoing = new ArrayDeque<>();

    void enqueue(int value) {
        incoming.push(value);
    }

    int dequeue() {
        moveIfNeeded();
        if (outgoing.isEmpty()) throw new IllegalStateException("Queue is empty");
        return outgoing.pop();
    }

    private void moveIfNeeded() {
        if (outgoing.isEmpty()) {
            while (!incoming.isEmpty()) outgoing.push(incoming.pop());
        }
    }

    public static void main(String[] args) {
        Intermediate14_QueueWithStacks queue = new Intermediate14_QueueWithStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
    }
}