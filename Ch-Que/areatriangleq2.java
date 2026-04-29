class Triangle {
    private double a, b, c;

    // Constructor with fixed sides
    Triangle() {
        a = 3;
        b = 4;
        c = 5;
    }

    double getPerimeter() {
        return a + b + c;
    }

    double getArea() {
        // Heron's formula
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}

public class areatriangleq2 {
    public static void main(String[] args) {
        Triangle t = new Triangle();
        System.out.println("Perimeter of Triangle: " + t.getPerimeter());
        System.out.println("Area of Triangle: " + t.getArea());
    }
}
