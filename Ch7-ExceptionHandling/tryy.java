           //TRY CATCH BLOCK
public class tryy {
    public static void main(String[] args) {
        System.out.println("Program started");
        int a =10, b=0,c;
        try {
             c = a / b; // ArithmeticException
            System.out.println(c);
        } 
         catch (Exception e) {
            System.out.println("cannot divide by zero");
        } 
        System.out.println("Program ended");
    }
}