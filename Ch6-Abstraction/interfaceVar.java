      //Interface class

interface customerRaj{
    int amt=5;  //public +static + final by default
    void purchase(); //public +abstract by default
}

class sellerSanju implements customerRaj{

    @Override
    public void purchase(){
        //amt =7; // we cannot change value of final variable
        System.out.println("Raj needs "+amt+" kg rice");
    }
}

public class interfaceVar {
    public static void main(String[] args) {
    customerRaj obj = new sellerSanju();
    obj.purchase();
   }
}
