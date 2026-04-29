 import java.util.*;

public class ListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("Rits");
        names.add("Aryan");
        names.add("Mehul");
        names.add("Aryan");  // duplicate allowed

        System.out.println("Full List: " + names);

        System.out.println("Element at index 1: " + names.get(1));

        names.set(2, "Karan");   // replace Mehul with Karan
        System.out.println("After set: " + names);

        names.remove(0);         // remove element at index 0
        System.out.println("After remove: " + names);

        System.out.println("Sublist (0 to 2): " + names.subList(0, 2));
    }
}
 
