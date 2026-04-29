//DEFAULT CONSTRUCTOR

 class A {
    
    int a;
    String b;
    boolean c;

        A(){     //agar ye nhi hoga 
                    //tab bhi constructor call hota
        a=100;
        b = "Ritesh Yadav";  
        c= true;

    }

    void show(){
        System.out.println(a+" "+b+" "+c);
    }
    
}

class B1{

    public static void main(String[] args) {
       
        A ref = new A();  //Constructor call
        ref.show();
    }
}
