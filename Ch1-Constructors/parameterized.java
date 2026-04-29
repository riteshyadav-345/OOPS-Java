//Parameterized CONSTRUCTOR

 class A {
    
    int x,y;

    A(int a,int b){     //agar ye nhi hoga               
      y=b;            //  //tab bhi constructor call hota
      x=a;
    }

     A(int a,String b){                 
      System.out.println(a+" "+b);
    }



    void show(){
        System.out.println(x+" "+y);
    }
    
}

class parameterized{

    public static void main(String[] args) {
       
        A r = new A(100,200);  //Constructor call
        A ref = new  A(10,"Ritesh Yadav");
        r.show();
    
    }
}
