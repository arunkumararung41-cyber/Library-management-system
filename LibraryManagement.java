import java.util.*;

// Encapsulation
class Book {
    private int id;
    private String name;
    private boolean isIssued;

    public Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.isIssued = false;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }
}

// Abstraction
abstract class User {
    String name;
    public User(String name) {
        this.name = name;
    }

    abstract void role();
}

// Inheritance
class Student extends User {
    public Student(String name) {
        super(name);
    }

    void role() {
        System.out.println(name + " is a Student");
    }
}

class Admin extends User {
    public Admin(String name) {
        super(name);
    }

    void role() {
        System.out.println(name + " is an Admin");
    }
}

// Main Class
public class LibraryManagement {
    static List<Book> books = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        books.add(new Book(1, "Java Basics"));
        books.add(new Book(2, "OOP Concepts"));
        books.add(new Book(3, "Data Structures"));
        books.add(new Book(4, "Algorithms"));
        books.add(new Book(5, "Database Systems"));
        books.add(new Book(6, "Operating Systems"));
        books.add(new Book(7, "Computer Networks"));
        books.add(new Book(8, "Software Engineering"));
        books.add(new Book(9, "Artificial Intelligence"));  
        books.add(new Book(10, "Machine Learning"));

        while (true) {
            System.out.println("\n1. Show Books\n2. Issue Book\n3. Return Book\n4. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    issueBook(id);
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int rid = sc.nextInt();
                    returnBook(rid);
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }

    static void showBooks() {
        for (Book b : books) {
            System.out.println(b.getId() + " - " + b.getName() + 
                (b.isIssued() ? " (Issued)" : " (Available)"));
        }
    }

    // Polymorphism concept (method usage)
    static void issueBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && !b.isIssued()) {
                b.issueBook();
                System.out.println("Book Issued!");
                return;
            }
        }
        System.out.println("Book not available");
    }

    static void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && b.isIssued()) {
                b.returnBook();
                System.out.println("Book Returned!");
                return;
            }
        }
        System.out.println("Invalid Book ID");
    }
}