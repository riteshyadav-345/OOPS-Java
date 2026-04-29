class AdditionThread extends Thread {
    private int a, b;

    AdditionThread(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void run() {
        int sum = a + b;
        System.out.println("Addition: " + sum);
    }
}

class SubtractionThread extends Thread {
    private int a, b;

    SubtractionThread(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void run() {
        int diff = a - b;
        System.out.println("Subtraction: " + diff);
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        int num1 = 20, num2 = 10;

        AdditionThread t1 = new AdditionThread(num1, num2);
        SubtractionThread t2 = new SubtractionThread(num1, num2);

        t1.start();  // Start addition thread
        t2.start();  // Start subtraction thread
    }
}
