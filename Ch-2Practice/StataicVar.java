// Static Variable

import java.util.*;
class Counter{
    private static int count =0;

    public Counter(){
        count++;
    }

    public static int getCount(){
        return count;
    }
}


public class StataicVar{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        System.out.println("Count: "+Counter.getCount());

    }
}


