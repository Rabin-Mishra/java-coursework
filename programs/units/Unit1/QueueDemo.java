import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {
        // Queue: FIFO (first in, first out)
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("Aarav"); queue.offer("Sita"); queue.offer("Bikash");
        System.out.println("queue = " + queue + ", peek = " + queue.peek());
        System.out.println("poll -> " + queue.poll() + ", now " + queue);

        // Stack: LIFO (last in, first out) using ArrayDeque (replaces old Stack class)
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10); stack.push(20); stack.push(30);
        System.out.println("stack = " + stack + ", pop -> " + stack.pop() + ", now " + stack);

        // PriorityQueue: smallest (highest priority) first
        PriorityQueue<Integer> pq = new PriorityQueue<>(List.of(45, 12, 78, 5, 30));
        System.out.print("PriorityQueue removes in order: ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.println();

        PriorityQueue<Integer> maxPq = new PriorityQueue<>(Comparator.reverseOrder());
        maxPq.addAll(List.of(45, 12, 78, 5, 30));
        System.out.println("max-heap peek = " + maxPq.peek());
    }
}
