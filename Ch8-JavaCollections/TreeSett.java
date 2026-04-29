import java.util.*;

public class TreeSett {
    public static void main(String args){
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(10);
        treeSet.add(20);
        treeSet.add(30);
        treeSet.add(40);
        treeSet.add(10); // Duplicate element, will not be added

        System.out.println(treeSet);
        System.out.println(treeSet.size());
        System.out.println(treeSet.contains(20)); // Check if 20 is in the set

        treeSet.remove(30); // Remove element 30
        System.out.println(treeSet);

        for(int num : treeSet){
            System.out.println(num);
        }
    }
}
