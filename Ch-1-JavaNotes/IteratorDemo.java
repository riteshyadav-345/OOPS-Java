import java.util.*;

public class IteratorDemo{
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Rits");
        names.add("Aryan");
        names.add("Mehul");

        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);

            if (name.equals("Aryan")) {
                it.remove();  // safe removal during iteration
            }
        }

        System.out.println("After removal: " + names);
    }
}

