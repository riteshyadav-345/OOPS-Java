           //Multiple Inheritance using Interface

// class A{
//     void show(){
//         System.out.println("Class A method");
//     }
// }

// class B{
//         void show(){
//             System.out.println("Class B method");
//         }
// }     

//isi upar ko solve karne ke liye hum interface ka use karenge

interface A{
    void show();
}

interface B{
    void show();
}



class Multipleinherinterface implements A,B{  //Multiple Inheritance using Interface

    public void show(){  //we can not use public here because interface method is by default public
        System.out.println("Interface method");
    }
    public static void main(String[] args) {
        Multipleinherinterface obj = new Multipleinherinterface();
        obj.show();
        
    }

}




