

public class multrycatch {
    public static void main(String[] args) {
        
        try{
            int a =10, b=0,c;
            c = a / b; // ArithmeticException
            System.out.println(c);
        } 
         catch (ArithmeticException e) {
            System.out.println("cannot divide by zero");
        }

        try{
            int a[]={10,20,30};
            System.out.println(a[5]);
        }

        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException caught");
        }
    }
}
