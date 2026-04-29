import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarksManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Map<String, Integer>> students = new HashMap<>();

        // Example: Input students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            Map<String, Integer> marks = new HashMap<>();
            System.out.print("Enter number of subjects for " + name + ": ");
            int m = sc.nextInt();
            sc.nextLine(); // consume newline

            for (int j = 0; j < m; j++) {
                System.out.print("Enter subject name: ");
                String subject = sc.nextLine();
                System.out.print("Enter marks: ");
                int mark = sc.nextInt();
                sc.nextLine(); // consume newline

                marks.put(subject, mark);
            }

            students.put(name, marks);
        }

        // Display all students with their marks
        System.out.println("\nStudent Marks:");
        for (String student : students.keySet()) {
            System.out.println("Student: " + student);
            Map<String, Integer> marks = students.get(student);
            for (String subject : marks.keySet()) {
                System.out.println("  " + subject + ": " + marks.get(subject));
            }
        }

        // Find student with highest total marks
        String topStudent = "";
        int highestTotal = 0;
        for (String student : students.keySet()) {
            int total = 0;
            for (int mark : students.get(student).values()) {
                total += mark;
            }
            if (total > highestTotal) {
                highestTotal = total;
                topStudent = student;
            }
        }

        System.out.println("\nStudent with highest total marks: " + topStudent +
                           " (" + highestTotal + " marks)");

        sc.close();
    }
}
