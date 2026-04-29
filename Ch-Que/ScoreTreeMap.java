import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class ScoreTreeMap {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        
        TreeMap<String, Integer> categoryScores = new TreeMap<>();

        // Loop 'n' times to read each category and score
        for (int i = 0; i < n; i++) {
            String category = scanner.next(); // Read the category name
            int score = scanner.nextInt();    // Read the score


            categoryScores.put(category, categoryScores.getOrDefault(category, 0) + score);
        }

        // Iterate through the TreeMap to print category and total score
        for (Map.Entry<String, Integer> entry : categoryScores.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }

        scanner.close();
    }
}



// import java.util.*;

// public class ScoreTreeMap {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         // Read number of entries
//         int n = sc.nextInt();
//         sc.nextLine(); // consume newline

//         // TreeMap to store category and total score (sorted by category name)
//         TreeMap<String, Integer> map = new TreeMap<>();

//         // Read category and score pairs
//         for (int i = 0; i < n; i++) {
//             String input = sc.nextLine();
//             String[] parts = input.split(" ");
//             String category = parts[0];
//             int score = Integer.parseInt(parts[1]);

//             // Add or update total score
//             map.put(category, map.getOrDefault(category, 0) + score);
//         }

//         // Display results
//         for (Map.Entry<String, Integer> entry : map.entrySet()) {
//             System.out.println(entry.getKey() + ": " + entry.getValue());
//         }

//         sc.close();
//     }
// }
