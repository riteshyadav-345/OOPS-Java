import java.util.ArrayList;
import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        // Split string into words
        String[] words = input.split("\\s+");
        ArrayList<String> wordList = new ArrayList<>(); 

        // Add words to ArrayList
        for (String word : words) {
            wordList.add(word);
        }

        // Find the largest word
        String largest = wordList.get(0);  // Assume first word is largest initially
        for (String word : wordList) {
            if (word.length() > largest.length()) {
                largest = word;
            }
        }

        System.out.println("The largest word is: " + largest);
        sc.close();
    }
}

