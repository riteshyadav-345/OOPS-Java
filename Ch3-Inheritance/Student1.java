//Single Inheritance


class Student{    //Super class
    protected int rollno,marks;  //ye protected is used to access in subclass
    String name; 
     void input(){ //agar ham private use karte hai to subclass me access nhi kar payenge
        System.out.println("Enter roll no and marks: ");
    }   
}

    class Student1 extends Arr{  //Sub class
        
        void display(){
            rollno =70;
            marks=90;
            name="Ritesh";
          System.out.println("Roll no: "+rollno+" Marks: "+marks+" Name: "+name);
        }
public static void main(String[] args) {
            Student1 s1 = new Student1();
            s1.input();
            s1.display();
        }
    }

