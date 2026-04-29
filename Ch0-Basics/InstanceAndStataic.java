class Student {
    static String schoolName = "DPS";  // sab students ka school ek hi = static variable
    String name;                       // har student ka naam alag  = instance variable

    Student(String n) {
        name = n;
    }

    void show() {
        System.out.println(name + " studies in " + schoolName);
    }
}

public class InstanceAndStataic {
    public static void main(String[] args) {
        Student s1 = new Student("Rohan");
        Student s2 = new Student("Priya");

        s1.show();
        s2.show();

        // Ab school badal diya
        Student.schoolName = "KV";

        s1.show();
        s2.show();
    }
}

// Agar tumhare paas 100 students hain,
// to har ek ka naam alag hoga (instance variable),
// par school sabka same hoga (static variable).
