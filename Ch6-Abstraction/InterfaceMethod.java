                //INTERFACE METHOD
interface client{
    void webdesign(); //by default public and abstract'
    void webdevelop(); //by default public and abstract
}

abstract class RajTech implements client{

    @override
    public void webdesign(){
        System.out.println("Web design is done by RajTech");
    }
     
}

 class RahulTech extends RajTech{

    @override
    public void webdevelop(){
        System.out.println("Web design is done by RahulTech");
    }
     
}


public class InterfaceMethod {
    public static void main(String[] args) {
        RajTech obj = new RahulTech();
        obj.webdesign();
        obj.webdevelop();
    }
    
}
