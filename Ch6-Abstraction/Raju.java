               //Interface 

import java.util.*;
interface client {
    void input(); //by default public and abstract
    void output(); //by default public and abstract
}

class Raju implements client {
    String name;
    double sal;
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name");
        name = sc.nextLine();
        System.out.println("Enter salary");
        sal = sc.nextDouble();
    }

public void output(){
        System.out.println("Name: "+name);
        System.out.println("Salary: "+sal);
    }
    public static void main(String[] args) {
        Raju obj = new Raju();
        obj.input();
        obj.output();
}
}



