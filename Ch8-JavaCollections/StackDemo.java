
 import java.util.*;  
 
public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println(stack);
        System.out.println(stack.size());
        System.out.println(stack.peek()); //ye last element ko print karega

        stack.pop(); // ye last element ko remove kar dega
        System.out.println(stack);

        for(int i=0;i<stack.size();i++){
            System.out.println(stack.get(i));
        }
    }
}