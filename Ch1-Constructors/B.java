//DEFAULT CONSTRUCTOR

 class A {
    
    int a;
    String name;

        A(){     //agar ye nhi hoga 
                    //tab bhi constructor call hota
        a=0;
        name = null;  
    }

    void show(){
        System.out.println(a+" "+name);
    }
    
}

class B{

    public static void main(String[] args) {
       
        A ref = new A();  //Constructor call
        ref.show();
    }
}
