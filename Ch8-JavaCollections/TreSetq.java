   //To check treset is subset of another treset
import java .util.*;
public class TreSetq {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            TreeSet<Integer> set1 = new TreeSet<>();
            TreeSet<Integer> set2 = new TreeSet<>();

            System.out.print("Enter number of elements in TreeSet 1: ");
            int n1 = sc.nextInt();
            System.out.println("Enter elements of TreeSet 1:");
            for (int i = 0; i < n1; i++) {
                set1.add(sc.nextInt());
            }

            System.out.print("Enter number of elements in TreeSet 2: ");
            int n2 = sc.nextInt();
            System.out.println("Enter elements of TreeSet 2:");
            for (int i = 0; i < n2; i++) {
                set2.add(sc.nextInt());
            }

            // Check if set1 is subset of set2
            if (set2.containsAll(set1)) {
                System.out.println("TreeSet 1 is a subset of TreeSet 2");
            } else {
                System.out.println("TreeSet 1 is NOT a subset of TreeSet 2");
            }

            // Check if set2 is subset of set1
            if (set1.containsAll(set2)) {
                System.out.println("TreeSet 2 is a subset of TreeSet 1");
            } else {
                System.out.println("TreeSet 2 is NOT a subset of TreeSet 1");
            }
            sc.close();
    }
}


