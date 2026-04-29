import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size and elements
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Remove duplicates using LinkedHashSet (preserves order)
        LinkedHashSet<Integer> set = new LinkedHashSet<>(list);

        // Convert back to ArrayList if needed
        ArrayList<Integer> uniqueList = new ArrayList<>(set);

        // Display result
        System.out.println("ArrayList after removing duplicates:");
        for (int num : uniqueList) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
