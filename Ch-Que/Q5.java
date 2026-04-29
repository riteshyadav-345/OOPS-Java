import java.util.*;

class Complex {
    int real, imag;

    Complex(int r, int i) {
        real = r;
        imag = i;
    }

    Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }

    Complex subtract(Complex c) {
        return new Complex(this.real - c.real, this.imag - c.imag);
    }

    Complex multiply(Complex c) {
        int r = this.real * c.real - this.imag * c.imag;
        int i = this.real * c.imag + this.imag * c.real;
        return new Complex(r, i);
    }

    void display() {
        if (imag >= 0)
            System.out.println(real + " + " + imag + "i");
        else
            System.out.println(real + " - " + (-imag) + "i");
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter real part of first complex number: ");
        int r1 = sc.nextInt();
        System.out.print("Enter imaginary part of first complex number: ");
        int i1 = sc.nextInt();

        System.out.print("Enter real part of second complex number: ");
        int r2 = sc.nextInt();
        System.out.print("Enter imaginary part of second complex number: ");
        int i2 = sc.nextInt();

        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);

        System.out.print("Sum: ");
        c1.add(c2).display();

        System.out.print("Difference: ");
        c1.subtract(c2).display();

        System.out.print("Product: ");
        c1.multiply(c2).display();

        sc.close();
    }
}













// class Employee {
//     String name;
//     int yearOfJoining;
//     double salary;
//     String address;

//     // Constructor
//     Employee(String name, int year, double salary, String address) {
//         this.name = name;
//         this.yearOfJoining = year;
//         this.salary = salary;
//         this.address = address;
//     }
// }

// public class Q5 {
//     public static void main(String[] args) {
//         // Creating 3 employees
//         Employee e1 = new Employee("Robert", 1994, 20000, "64C- WallsStreat");
//         Employee e2 = new Employee("Sam", 2000, 22000, "68D- WallsStreat");
//         Employee e3 = new Employee("John", 1999, 25000, "26B- WallsStreat");

//         // Printing header
//         System.out.printf("%-10s %-15s %-10s %s%n", "Name", "Year of joining", "Salary", "Address");

//         // Printing employee details
//         System.out.printf("%-10s %-15d %-10.2f %s%n", e1.name, e1.yearOfJoining, e1.salary, e1.address);
//         System.out.printf("%-10s %-15d %-10.2f %s%n", e2.name, e2.yearOfJoining, e2.salary, e2.address);
//         System.out.printf("%-10s %-15d %-10.2f %s%n", e3.name, e3.yearOfJoining, e3.salary, e3.address);
//     }
// }
