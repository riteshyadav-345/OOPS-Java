import java.util.Scanner;

/**
 * A class to represent a general student.
 * It holds the basic details applicable to any student.
 */
class Student {
    String name;
    int id;
    char grade;

    // Constructor to initialize student details
    public Student(String name, int id, char grade) {
        this.name = name;
        this.id = id;
        this.grade = grade;
    }

    // Method to display the student's details
    public void displayDetails() {
        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Grade: " + grade);
    }
}

/**
 * A class to represent a graduate student.
 * It inherits from the Student class and adds a thesis topic.
 */
class GraduateStudent extends Student {
    String thesisTopic;

    // Constructor to initialize graduate student details
    public GraduateStudent(String name, int id, char grade, String thesisTopic) {
        // Call the constructor of the parent class (Student)
        super(name, id, grade);
        this.thesisTopic = thesisTopic;
    }

    /**
     * Overrides the displayDetails method of the Student class
     * to include the thesis topic in the output.
     */
    @Override
    public void displayDetails() {
        // Call the displayDetails method of the parent class
        super.displayDetails();
        // Add the thesis topic to the output
        System.out.println("Thesis Topic: " + thesisTopic);
    }
}

/**
 * The main class that runs the program.
 * It takes user input and displays the details of a graduate student.
 */
public class GradingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Input for Student Details ---
        System.out.println("Enter details for a student:");
        System.out.print("Name: ");
        String studentName = scanner.nextLine();

        System.out.print("ID: ");
        int studentId = scanner.nextInt();

        System.out.print("Grade: ");
        char studentGrade = scanner.next().charAt(0);

        // Consume the leftover newline character from the input buffer
        scanner.nextLine();

        // --- Input for Graduate Student Details ---
        System.out.println("\nEnter details for a graduate student:");
        System.out.print("Thesis Topic: ");
        String thesisTopic = scanner.nextLine();

        // Create a new GraduateStudent object with the collected details
        GraduateStudent graduateStudent = new GraduateStudent(studentName, studentId, studentGrade, thesisTopic);

        // Display the details of the graduate student
        graduateStudent.displayDetails();

        scanner.close();
    }
}
