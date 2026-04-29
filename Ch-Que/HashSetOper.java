import java.util.*;
public class HashSetOper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashSet<Integer> set1 = new HashSet<>();
        int n1 = sc.nextInt();
        for(int i=0;i<n1;i++){
            set1.add(sc.nextInt());
        }

        HashSet<Integer> set2=new HashSet<>();
        int n2 = sc.nextInt();
        for(int i=0;i<n2;i++){
            set2.add(sc.nextInt());
        }

        HashSet<Integer> Union= new HashSet<>(set1);
        Union.addAll(set2);
        System.out.println("Union: "+Union);

        HashSet<Integer> Intersection= new HashSet<>(set1);
        Intersection.retainAll(set2);
        System.out.println("Intersection: "+Intersection);

        HashSet<Integer> Difference = new HashSet<>(set1);
        Difference.removeAll(set2);
        System.out.println("Diff: "+Difference);
        sc.close();
    }
}
