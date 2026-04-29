            //INTERFACE DEFAULT METHOD (JDK 1.8)

interface A{
    void a1(); //public + abstract 
    void a2();  //public + abstract 
    //void a3(){} // not allowed  sab ko override karna padega
    //interface me variables by default static + final hote hai
    default void a3(){ //default method (JDK 1.8)
        System.out.println("a3 method");
    }
}

class B implements A{
    public void a1(){
        System.out.println("a1 method");
    }
    public void a2(){
        System.out.println("a2 method");
    }
}

class C implements A{
    public void a1(){
        System.out.println("a1 method");
    }
    public void a2(){
        System.out.println("a2 method");
    }
}

class D implements A{
    public void a1(){
        System.out.println("a1 method");
    }
    public void a2(){
        System.out.println("a2 method");
    }
}

public class inter {
    public static void main(String[] args) {
        A obj = new B();
        obj.a1();
        obj.a2();

        A obj2 = new C();
        obj2.a1();
        obj2.a2();

        A obj3 = new D();
        obj3.a1();
        obj3.a2();
    }
}
