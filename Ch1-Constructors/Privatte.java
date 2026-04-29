//PRIVATE CONSTRUCTOR

class Privatte{
    int a;
    double b;
    String c;

    private Privatte(){
        a=10;
        b=34.6;
        c="Ritesh Yadav";
        System.out.println(a+" "+b+" "+c);
    }
    public static void main(String[] args) {
        
        Privatte r = new Privatte();
    }
}



//Note: Private constructor can be called only inside the class.
// It cannot be called outside the class. 
//Hence, we have created the main method inside the same class.

//class privatte1{
    //public static void main(String[] args) {
        
        //Privatte r = new Privatte();  //Error: constructor Privatte() is not visible
    //}
//}


