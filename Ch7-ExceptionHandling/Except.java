class A{
    main(){
        int a=10,b =0;
        int c = a/b; //ArithmeticException
        System.out.println(c);
    }
}

public class Except {
    public static void main(String[] args) {
        A obj = new A();
        obj.main();
    }
}