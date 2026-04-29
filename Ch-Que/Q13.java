import java.util.Scanner;
import java.util.TreeSet;

public class Q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> numbers = new TreeSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        // Display all elements
        System.out.println("TreeSet Elements: " + numbers);

        // Minimum element
        if (!numbers.isEmpty()) {
            System.out.println("Minimum element: " + numbers.first());

            // Maximum element
            System.out.println("Maximum element: " + numbers.last());
        } else {
            System.out.println("TreeSet is empty.");
        }
        sc.close();
    }
}
 
 