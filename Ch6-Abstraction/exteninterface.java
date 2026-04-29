interface Gill{
    void add();
}

interface Raj extends Gill{

     
    void sub();
}

class Ankit implements Raj{
    @override

    public void add(){
        int a=10,b=20,c;
        c=a+b;
        System.out.println("Addition is: "+c);
    }

     @override

    public void sub(){
        int a=30,b=20,c;
        c=a-b;
        System.out.println("Subtraction is: "+c);
    }
}


public class exteninterface {
    public static void main(String[] args) {
        Ankit obj = new Ankit();
        obj.add();
        obj.sub();
    }
    
}




