// CONSTRUCTOR OVERLOADING
class A{
    int a;
    double b;
    String c;

     A(){
        a=100;
        b=45;
        c="Ritesh Yadav";
     }
     A(int x){
        a=x;
     }
     A(double y,String z){
        b=y;
        c=z;
     }
}


class Constrover{
    public static void main(String[] args) {
    A ref1 = new A();
    A ref2 = new A(10);
    A ref3 = new A(34.6,"Ritesh Yadav");
    
    System.out.println(ref1.a+" "+ref1.b+" "+ref1.c);
    System.out.println(ref2.a+" "+ref2.b+" "+ref2.c);
    System.out.println(ref3.a+" "+ref3.b+" "+ref3.c);
}

}
