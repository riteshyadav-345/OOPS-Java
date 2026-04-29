//Multiple Catch block

public class Mulcatch {
    public static void main(String[] args) {
        
        try{
            int a =10, b=0,c;
            c = a / b; // ArithmeticException
            System.out.println(c);

            int arr[]={10,20,30};
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException

            String str = "ankit";
            System.out.println(str.toUpperCase()); // NullPointerException
        } 

        catch(ArithmeticException e){
            System.out.println("cannot divide by zero");
        }
        catch(NullPointerException e){
            System.out.println("NullPointerException caught");
        }
        catch(Exception e){
            System.out.println("All type exception caught");
        }
        System.out.println("Program ended");
    }

}
