import java.util.*;
public class Vektor {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);

        System.out.println(vector);
        System.out.println(vector.size());
        System.out.println(vector.get(2)); // ye 2nd index ka element print karega

        vector.remove(1); // ye 1st index ka element remove kar dega
        System.out.println(vector);

        for(int i=0;i<vector.size();i++){
            System.out.println(vector.get(i));
        }
    }
}
