//COPY CONSTRUCTOR


class A{
    int a; String b;
    A(){
        a=10;
        b = "Ritesh Yadav";
        System.out.println(a+""+b);
    }
    A(A ref){
        a=ref.a;
        b=ref.b;
        System.out.println(a+""+b);
    }
}

public class CopyCon {
    public static void main(String[] args) {
        A obj1 = new A();
        A obj2 = new A(obj1);
    }
    
}
