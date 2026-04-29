//Priority Queue in Java
import java.util.*;
public class PriorityQueueDemo {
    public static void main(String[] args) {
        // Create a PriorityQueue
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Add elements to the PriorityQueue
        pq.add(30);
        pq.add(10);
        pq.add(20);
        pq.add(5);

        System.out.println("Priority Queue: " + pq);

        // Peek at the head of the queue
        System.out.println("Head of the queue: " + pq.peek());

        // Remove elements from the PriorityQueue
        while (!pq.isEmpty()) {
            System.out.println("Removing: " + pq.poll());
            System.out.println("Current Queue: " + pq);
        }
    }
}



// import java.util.*;
 
// class PriorityQueueDemo {
   
//       // Main Method
//     public static void main(String args[])
//     {
//         // Creating empty priority queue
//         PriorityQueue<Integer> pQueue = new PriorityQueue<Integer>();
 
//         // Adding items to the pQueue using add()
//         pQueue.add(10);
//         pQueue.add(20);
//         pQueue.add(15);
 
// // Printing the top element of PriorityQueue
//         System.out.println(pQueue.peek());
 
//         // Printing the top element and removing it
//         // from the PriorityQueue container
//         System.out.println(pQueue.poll());
 
//         // Printing the top element again
//         System.out.println(pQueue.peek());
//     }
//  }
//  Output
//  10
//  10
//  15
