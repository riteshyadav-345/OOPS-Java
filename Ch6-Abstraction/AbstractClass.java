//Abstract 

abstract class animal{
    animal(){
        System.out.println(" All Animals .. ");
    }
    public abstract void sound();

}

class Dog extends animal{
    Dog(){  //constructor 
        super();
    }
    public void sound(){
        System.out.println("Bark");
    }

}

class Lion extends animal{
    public void sound(){
        System.out.println("Roar");
    }   

}


public class AbstractClass {
    public static void main(String[] args) {
        animal obj = new Dog(); // it will give error if we try to create object of abstract class
        Dog d = new Dog();
        d.sound();
        Lion l = new Lion();
        l.sound();
    }
    
}
