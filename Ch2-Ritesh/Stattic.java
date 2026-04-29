
class Stattic{

    Stattic(){
        System.out.println("Constructor");
    }

{
System.out.println("Hello World");

}
static{   //static block sabse pehle execute hota hai
        System.out.println("Static Block sabse pahele execute hota hai");
    }
    public static void main(String[] args) {
       Stattic r = new Stattic();  
   }
}

