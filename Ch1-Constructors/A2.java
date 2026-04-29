// CONSTRUCTOR OVERLOADING
class A2{
    int a;
    double b;
    String c;

    private A2(){
        a=100;
        b=45;
        c="Ritesh Yadav";
     }
     A2(int x){   //agar ise default constructor bana diya to error aayega
        a=x;
     }
     A2(double y,String z){
        b=y;
        c=z;
     }

      public static void main(String[] args) {
    A2 ref1 = new A2();
    A2 ref2 = new A2(10);
    A2 ref3 = new A2(34.6,"Ritesh Yadav");
    
    System.out.println(ref1.a+" "+ref1.b+" "+ref1.c);
    System.out.println(ref2.a+" "+ref2.b+" "+ref2.c);
    System.out.println(ref3.a+" "+ref3.b+" "+ref3.c);
    }
}


