

public class EnumerationDemo {
    public static void main(String[] args) {
        // Create a Vector and add some elements
        java.util.Vector<String> vector = new java.util.Vector<>();
        vector.add("Apple");
        vector.add("Banana");
        vector.add("Cherry");

        // Get the Enumeration object
        java.util.Enumeration<String> e = vector.elements();

        // Iterate through the elements using Enumeration
        while (e.hasMoreElements()) {
            String element = e.nextElement();
            System.out.println(element);
        }
    }
}



 
//  public class Test {
 
//  public static void main(String[] args)
//  {
 
//  Vector v = new Vector();     // Creating a vector object
//  for (int i = 0; i < 10; i++)    // Adding elements to vector
//  v.addElement(i);
//  System.out.println(v);     //
//  Enumeration e = v.elements();  // At beginning e(cursor) will point to index just before the first element in v                                 
//  while (e.hasMoreElements()) {
//  int i = (Integer)e.nextElement();
//  System.out.print(i + " ");
//  }
//  }
//  }
