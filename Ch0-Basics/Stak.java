import java.util.*;

public class Stak{
    public static void main(String[] args){
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);


        System.out.println("Stack after push: " + stack);
        System.out.println("top element: " +stack.peek());


        int removed = stack.pop();
        System.out.println("Popped element: " + removed);
        System.out.println("Stack after Pop: "+stack);


        System.out.println("Position of 20: "+stack.search(20));

        System.out.println("Is stack empty? "+stack.empty());


    }
}

