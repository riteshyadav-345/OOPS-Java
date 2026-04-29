import java.util.*


public class HashSett {
    public static void main(String[] args) {
        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(10);
        hashSet.add(20);
        hashSet.add(30);
        hashSet.add(40);
        hashSet.add(10); // Duplicate element, will not be added

        System.out.println(hashSet);
        System.out.println(hashSet.size());
        System.out.println(hashSet.contains(20)); // Check if 20 is in the set

        hashSet.remove(30); // Remove element 30
        System.out.println(hashSet);

        for(int num : hashSet){
            System.out.println(num);
        }
    }
}
