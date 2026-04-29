import java.util.*;

public class DequeueDemo {
    public static void main(String[] args) {
        java.util.Deque<String> deque = new java.util.ArrayDeque<>();

        // Adding elements to the front and back
        deque.addFirst("First");
        deque.addLast("Last");
        deque.addFirst("New First");
        deque.addLast("New Last");

        System.out.println("Deque: " + deque);

        // Removing elements from the front and back
        String front = deque.removeFirst();
        String back = deque.removeLast();

        System.out.println("Removed from front: " + front);
        System.out.println("Removed from back: " + back);
        System.out.println("Deque after removals: " + deque);

        // Peek at the front and back elements without removing
        String peekFront = deque.peekFirst();
        String peekBack = deque.peekLast();

        System.out.println("Peek front: " + peekFront);
        System.out.println("Peek back: " + peekBack);
    }
    
}
