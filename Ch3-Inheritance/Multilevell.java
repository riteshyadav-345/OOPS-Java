//Multilevel Inheritance

class A{   //Super class
    int a,b,c;
    void input(){
        a=10;
        b=20;
        c=a+b;
        System.out.println("Sum: "+c);
    }
    void sub(){
        a=200;
        b=100;
        c = a-b;
        System.out.println("Sub: "+c);
    }
}

class B extends A{   //subclass1
    void mul(){
        a=10;
        b=20;
        c=a*b;
        System.out.println("Mul: "+c);
    }
    void div(){
        a=200;
        b=10;
        c=a/b;
        System.out.println("Div: "+c);
    }   
}

class C extends B{   //subclass2
    void rem(){
        a=10;
        b = 3;
        c=a%b;
        System.out.println("Remainder: "+c);    
        
    }
 }

class Multilevell{   //main class
    public static void main(String[] args) {
        C obj = new C();
        obj.input();
        obj.sub();
        obj.mul();
        obj.div();
        obj.rem();
    }
}