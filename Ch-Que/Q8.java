abstract class Marks {
    abstract double getPercentage();  // abstract method
}

// Student A with marks in 3 subjects
class A extends Marks {
    int mark1, mark2, mark3;

    A(int m1, int m2, int m3) {
        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
    }

    @Override
    double getPercentage() {
        return (mark1 + mark2 + mark3) / 3.0;
    }
}

// Student B with marks in 4 subjects
class B extends Marks {
    int mark1, mark2, mark3, mark4;

    B(int m1, int m2, int m3, int m4) {
        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
        mark4 = m4;
    }

    @Override
    double getPercentage() {
        return (mark1 + mark2 + mark3 + mark4) / 4.0;
    }
}

public class Q8 {
    public static void main(String[] args) {
        // Creating objects with sample marks
        A studentA = new A(80, 90, 75);  // marks for 3 subjects
        B studentB = new B(85, 70, 90, 95);  // marks for 4 subjects

        System.out.println("Percentage of Student A: " + studentA.getPercentage() + "%");
        System.out.println("Percentage of Student B: " + studentB.getPercentage() + "%");
    }
}
