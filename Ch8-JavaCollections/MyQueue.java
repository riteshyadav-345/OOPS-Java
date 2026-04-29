import java.util.*;

public class MyQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println(queue);
        System.out.println(queue.size());
        System.out.println(queue.peek()); //ye first element ko print karega

        queue.poll(); // ye first element ko remove kar dega
        System.out.println(queue);

        for(int num : queue){
            System.out.println(num);
        }
    }
}
