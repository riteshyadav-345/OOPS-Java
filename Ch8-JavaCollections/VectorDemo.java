// public class VectorDemo {
//     public static void main(String[] args) {
//         java.util.Vector<Integer> v = new java.util.Vector<>();     // Creating a vector object
//         for (int i = 0; i < 10; i++)    // Adding elements to vector
//             v.addElement(i);
//         System.out.println(v);     //
//         java.util.Enumeration<Integer> e = v.elements();  // At beginning e(cursor) will point to index just before the first element in v                                 
//         while (e.hasMoreElements()) {
//             int i = (Integer)e.nextElement();
//             System.out.print(i + " ");
//         }
//     }
// }



import java.util.*;

public class VectorDemo {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();

        v.add("Rits");
        v.add("Aryan");
        v.add("Mehul");
        v.add("Aryan"); // duplicate allowed

        System.out.println("Vector: " + v);
        System.out.println("First element: " + v.firstElement());
        System.out.println("Last element: " + v.lastElement());

        v.remove(1); // remove Aryan at index 1
        System.out.println("After removal: " + v);
            
            v.set(1, "Karan"); //add set method to replace element at index 1 with "Karan"
            System.out.println("After set: " + v);
            
        
        }
    }

