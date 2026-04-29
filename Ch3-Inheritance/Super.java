


class A{
    int a=10;

}

class B extends A{
    int a=20;
    void show(){
        System.out.println(a);
        System.out.println(super.a);  //super keyword lagane se parent class ka variable access kar sakte hain
      }

}


public class Super{
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}