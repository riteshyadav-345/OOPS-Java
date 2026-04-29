import java.util.*;

class WordFrequency {
    public static void main(String[] args) {
        String text = "Java is fun and Java is powerful";

        // Split the text into words
        String[] words = text.toLowerCase().split("\\s+");

        // Use a HashMap to store word frequencies
        Map<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        // Display word frequencies
        System.out.println("Word Frequencies:");
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}





// import java.util.ArrayList;
// import java.util.Scanner;

// public class Q10 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a string:");
//         String input = sc.nextLine();

//         String[] words = input.split("\\s+");   //`` split by whitespace
//         ArrayList<String> wordList = new ArrayList<>();

//         for (String word : words) {   // Add all words to ArrayList
//             wordList.add(word.toLowerCase()); // convert to lowercase to treat same words equally
//         }

//         System.out.println("\nWord Frequencies:");
//         while (!wordList.isEmpty()) {
//             String word = wordList.get(0);
//             int count = 0;

//             for (String w : wordList) {   // Count frequency
//                 if (w.equals(word)) 
//                 count++;
//             }

//             System.out.println(word + " : " + count);

//             wordList.removeIf(w -> w.equals(word));   //// Remove all occurrences of the counted word
//         }

//         sc.close();
//     }
// }
