// //With stack

// import java.util.*;

// public class ReverseWithStack {
//     public static void main(String[] args) {
//         String input = "KOUPONKART";
//         Stack<Character> stack = new Stack<>();

//         // Push each character onto the stack
//         for (char ch : input.toCharArray()) {
//             stack.push(ch);
//         }

//         // Pop characters to reverse
//         StringBuilder reversed = new StringBuilder();
//         while (!stack.isEmpty()) {
//             reversed.append(stack.pop());
//         }

//         System.out.println("Reversed using Stack: " + reversed);
//     }
// }




// //without Stack

import java.util.*;

public class   Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String reversed = new StringBuilder(str).reverse().toString();

        System.out.println("Reversed string: " + reversed);
        sc.close();
    }
}
