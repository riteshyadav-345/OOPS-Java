import java.util.ArrayList;
import java.util.List;

// Book class
class Book {
    int bookId;
    String title;
    String author;
    boolean isIssued;

    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println(title + " has been issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not issued.");
        }
    }

    void displayBookInfo() {
        System.out.println("Book ID: " + bookId + ", Title: " + title +
                           ", Author: " + author + ", Issued: " + isIssued);
    }
}

// Base class Person
abstract class Person {
    int personId;
    String name;
    List<Book> borrowedBooks = new ArrayList<>();

    Person(int personId, String name) {
        this.personId = personId;
        this.name = name;
    }

    void displayInfo() {
        System.out.println("ID: " + personId + ", Name: " + name);
    }

    abstract int getMaxBooks();
}

// Student class
class Student extends Person {
    String courseName;
    int rollNo;

    Student(int personId, String name, String courseName, int rollNo) {
        super(personId, name);
        this.courseName = courseName;
        this.rollNo = rollNo;
    }

    @Override
    int getMaxBooks() {
        return 3;
    }
}

// Professor class
class Professor extends Person {
    String departmentName;

    Professor(int personId, String name, String departmentName) {
        super(personId, name);
        this.departmentName = departmentName;
    }

    @Override
    int getMaxBooks() {
        return 5;
    }
}

// Librarian class
class Librarian {
    String name;

    Librarian(String name) {
        this.name = name;
    }

    void issueBook(Book b, Person p) {
        if (b.isIssued) {
            System.out.println("Book " + b.title + " is already issued.");
        } else if (p.borrowedBooks.size() >= p.getMaxBooks()) {
            System.out.println(p.name + " cannot borrow more books.");
        } else {
            b.issueBook();
            p.borrowedBooks.add(b);
            System.out.println(p.name + " borrowed " + b.title);
        }
    }

    void returnBook(Book b, Person p) {
        if (p.borrowedBooks.contains(b)) {
            b.returnBook();
            p.borrowedBooks.remove(b);
            System.out.println(p.name + " returned " + b.title);
        } else {
            System.out.println(p.name + " did not borrow " + b.title);
        }
    }
}

// Library class (composition)
class Library {
    List<Book> books = new ArrayList<>();
    List<Person> members = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    void addMember(Person p) {
        members.add(p);
    }

    void displayBooks() {
        System.out.println("Books in Library:");
        for (Book b : books) {
            b.displayBookInfo();
        }
    }

    void displayMembers() {
        System.out.println("Library Members:");
        for (Person p : members) {
            p.displayInfo();
        }
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        // Create Library
        Library lib = new Library();

        // Add Books
        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Data Structures", "Mark Allen");
        Book b3 = new Book(103, "Algorithms", "Robert Sedgewick");
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        // Add Members
        Student s1 = new Student(1, "Alice", "CS", 101);
        Professor p1 = new Professor
