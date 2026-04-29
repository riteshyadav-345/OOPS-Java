import java.util.*;
public class Linkedlist {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println(list);
        System.out.println(list.size());
        System.out.println(list.get(2)); //ye us index pr konsa element hai vo print karega

        list.set(2, 100); // it update the elements of array
        System.out.println(list);
        list.remove(1); 
        System.out.println(list);
        list.add(3, 50); // 3rd index par 50 add karega
        System.out.println(list); // updated list print karega

        list.removeLast(); // ye last element ko remove kar dega
        System.out.println(list);

        // for(int i=0;i<list.size();i++){
        //     System.out.println(list.get(i));
        // }
        //or
            //by for each loop
            for(int num : list){
                System.out.println(num);
            }
        
    }
}
