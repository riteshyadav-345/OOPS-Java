class A{
    int a,b;
    static void show(){
       
        System.out.println("Hello World");
    }
    
    A(){
        a=30;
        b=40;
         System.out.println(a+" "+b);
    }
    {
        a=10;
        b=20;
        System.out.println(a+" "+b);//sabse pahele instance block chalega 
    }
}

public class Instancce{
    public static void main(String[] args) {
        A.show();  // isko agar upar rakhe to pahele call hoga 
        A obj = new A();
       // A.show();  // isko agar niche rakhe to baad me call hoga 
        
        
    }
}
