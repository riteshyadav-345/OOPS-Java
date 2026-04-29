import java.util.*;

public class Sett {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(10); // Duplicate element, will not be added

        System.out.println(set);
        System.out.println(set.size());
        System.out.println(set.contains(20)); // Check if 20 is in the set

        set.remove(30); // Remove element 30
        System.out.println(set);

        for(int num : set){
            System.out.print(num);
        }
    }
}