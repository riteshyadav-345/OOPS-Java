 import java.util.*;

class Triangle {
    private double a, b, c;

    // Constructor with sides as parameters
    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Method to calculate perimeter
    double getPerimeter() {
        return a + b + c;
    }

    // Method to calculate area using Heron's formula
    double getArea() {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

public class Q2 {
    public static void main(String[] args) {
        Triangle t = new Triangle(3, 4, 5);

        System.out.println("Perimeter of Triangle: " + t.getPerimeter());
        System.out.println("Area of Triangle: " + t.getArea());
    }
}
