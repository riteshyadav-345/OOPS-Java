//  class Rectangle {
//     private int length;
//     private int breadth;

//     Rectangle(int l,int b){
//         length =l;
//         breadth =b;
//     }

//     int Area(){
//         return length*breadth;
//     }
// }

// public class Q4{
//     public static void main(String[] args) {
//         Rectangle r1 = new Rectangle(4,5);
//         Rectangle r2 = new Rectangle(5,8);


//         System.out.println(r1.Area());
//         System.out.println(r2.Area());
//     }
// }




class Rectangle {
    int l,b;

    Rectangle(int l,int b){
        this.l = l;
        this.b =b;
    }

    int getArea(){
        return l*b;
    }
}

public class Q4{
    public static void main(String[] args){
        Rectangle r1 = new Rectangle(3,5);
        Rectangle r2 = new Rectangle(5,8);

        System.out.println("Area:"+r1.getArea());
        System.out.println("Area:"+r2.getArea());

    }
}





