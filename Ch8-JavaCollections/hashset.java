// import java.util.*;
// import java.util.HashSet;

// public class hashsetq {
//     public static void main(String[] args) {

//             Scanner sc = new Scanner(System.in);
//             HashSet<Integer> set1 = new HashSet<>();
//             HashSet<Integer> set2 = new HashSet<>();

//             System.out.print("Enter number of elements in Set 1: ");
//             int n1 = sc.nextInt();
//             System.out.println("Enter elements of Set 1:");
//             for (int i = 0; i < n1; i++) {
//                 set1.add(sc.nextInt());
//             }

//             System.out.print("Enter number of elements in Set 2: ");
//             int n2 = sc.nextInt();
//             System.out.println("Enter elements of Set 2:");
//             for (int i = 0; i < n2; i++) {
//                 set2.add(sc.nextInt());
//             }

//             // Union
//             HashSet<Integer> union = new HashSet<>(set1);
//             union.addAll(set2);
//             System.out.println("Union: " + union);

//             // Intersection
//             HashSet<Integer> intersection = new HashSet<>(set1);
//             intersection.retainAll(set2);
//             System.out.println("Intersection: " + intersection);

//             // Difference (set1 - set2)
//             HashSet<Integer> difference = new HashSet<>(set1);
//             difference.removeAll(set2);
//             System.out.println("Difference (set1 - set2): " + difference);
//             sc.close();
//         }
    
// }


import java .util.*;
public class hashset {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);

     int n1 = sc.nextInt();
     HashSet<Integer> set1 = new HashSet<>();
     for(int i=0;i<n1;i++){
        set1.add(sc.nextInt());
     }

     int n2 = sc.nextInt();
     HashSet<Integer> set2 = new HashSet<>();
     for(int i=0;i<n2;i++){
        set2.add(sc.nextInt());
     }

     HashSet<Integer> union = new HashSet<>(set1);
     union.addAll(set2);
     System.out.println("Union : "+union);

     HashSet<Integer> intersection = new HashSet<>(set1);
     intersection.retainAll(set2);
     System.out.println("intersection : "+intersection);

     HashSet<Integer> difference = new HashSet<>(set1);
     difference.removeAll(set2);
     System.out.println("diff: "+difference);


    }
}