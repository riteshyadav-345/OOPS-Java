import java .util.*;

 class Figure{
   void draw(){
            System.out.println("Drawing a fig: ");
        }
        void erase(){
            System.out.println("Erasing a fig");
        }
}

     class Circle extends Figure {
        void draw(){
            System.out.println("Drawing a circle: ");
        }
        void erase(){
            System.out.println("Erasing a Circle");
        }
    }

     class Triangle extends Figure{
        
        void draw(){
            System.out.println("Drawing a Triangle: ");
        }
       
        void erase(){
            System.out.println("Erasing a Triangle");
        }
    }

    class Square extends Figure{
        
       void draw(){
            System.out.println("Drawing a Square: ");
        }
        
       void erase(){
            System.out.println("Erasing a Square");
        }

    }

public class Shape {
    public static void main(String[] args) {
        Circle c = new Circle();
        Triangle t = new Triangle();
        Square s = new Square();
        c.draw();
        c.erase();
        s.draw();
        t.erase();
    }
}
