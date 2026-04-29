class MathUtils {
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        MathUtils m = new MathUtils();
        System.out.println(m.add(2, 3));         // calls int version
        System.out.println(m.add(2.5, 3.5));     // calls double version
        System.out.println(m.add(1, 2, 3));      // calls 3-arg version
    }
}
// Method Overloading: Same method name but different parameters (type or number)