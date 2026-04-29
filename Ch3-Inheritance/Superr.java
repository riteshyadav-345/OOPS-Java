


class A{
   void show(){
    System.out.println("Hello");
   }

}

class B extends A{
    
    void show(){
        super.show();  //super keyword lagane se parent class ka method access kar sakte hain
        System.out.println("Welcome");
      }

}


public class Superr{
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}

