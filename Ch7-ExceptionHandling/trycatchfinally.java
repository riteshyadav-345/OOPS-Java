//--- IGNORE ---TRY CATCH FINALLY BLOCK
public class trycatchfinally {
    public static void main(String[] args) {  
    
   try{
    System.out.println("Program started");
         int a =10, b=0,c;
         c = a / b; // ArithmeticException
         System.out.println(c);
   } 


   catch(ArithmeticException e){
    System.out.println("cannot divide by zero"); 
   }

   finally{
    System.out.println("Program ended");

   }
   System.out.println("Outside try catch finally block");
}
} 