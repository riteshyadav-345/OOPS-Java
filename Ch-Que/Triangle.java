// import java.util.*;

// public class Area {
//     private double a,b,c;
//     Area(){
//         a=3;
//         b=4;
//         c=5;
//     }
//     int getPerimeter(){
//         return a+b+c;
//     }

//     int getArea(){
//         return ((1.0/2.0)*(a*b));
//     }
    
// }

// public class Triangle {
//     public static void main(String[] args){
//         Area a= new Area();
//         System.out.println("Perimeter of Triangle: "+a.getPerimeter());
//         System.out.println("Area of Triangle: "+a.getArea());
//     }
    
// }





import java.util.*;

 class Area {
     double a,b,c;
    void setDim(double s1,double s2,double s3){
        this.a =s1;
        this.b = s2;
        this.c = s3;  
    }

    double getPerimeter(){
        return a+b+c;
    }

    double getArea(){
        return ((1.0/2.0)*(a*b));
    }
    
}

public class Triangle {
    public static void main(String[] args){
        Area a= new Area();
        a.setDim(3,4,5);
        System.out.println("Perimeter of Triangle: "+a.getPerimeter());
        System.out.println("Area of Triangle: "+a.getArea());
    }
    
}

