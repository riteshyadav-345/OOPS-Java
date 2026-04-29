import java.util.*;

public class Arr {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Rits");
        students.add("Aman");
        students.add("Sneha");

        System.out.println("Students: " + students);

        students.set(1, "Arjun");  // update karega
        students.remove("Sneha");  // ye  remove kar dega

        System.out.println("After changes: " + students);

        if (students.contains("Rits")) {
            System.out.println("Rits is in the list");
        }

        System.out.println("Size: " + students.size());
    }
}
