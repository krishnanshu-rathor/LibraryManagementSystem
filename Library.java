import java.util.*;

abstract class Person {
    protected String name;
    protected int id;
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public abstract void displayInfo();
}

class Member extends Person {
    public Member(String name, int id) {
        super(name, id);
    }
    public void displayInfo() {
        System.out.println("Member: " + name + ", ID: " + id);
    }
}

class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrow() {
        isBorrowed = true;
    }

    public void returned() {
        isBorrowed = false;
    }

    public void display() {
        System.out.println("Book: " + title + " by " + author + " | " + (isBorrowed ? "Borrowed" : "Available"));
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

    public void addBook(String title, String author) {
        books.add(new Book(title, author));
    }

    public void showBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    public void borrowBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title) && !b.isBorrowed()) {
                b.borrow();
                System.out.println("You borrowed: " + title);
                return;
            }
        }
        System.out.println("Book not available.");
    }

    public void returnBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title) && b.isBorrowed()) {
                b.returned();
                System.out.println("You returned: " + title);
                return;
            }
        }
        System.out.println("Invalid return.");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        lib.addBook("Java Basics", "James");
        lib.addBook("OOP Concepts", "Bjarne");

        Member m = new Member("Alice", 101);
        m.displayInfo();

        while (true) {
            System.out.println("\n1. Show Books\n2. Borrow Book\n3. Return Book\n4. Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 1) {
                lib.showBooks();
            } else if (choice == 2) {
                System.out.print("Enter book title to borrow: ");
                String title = sc.nextLine();
                lib.borrowBook(title);
            } else if (choice == 3) {
                System.out.print("Enter book title to return: ");
                String title = sc.nextLine();
                lib.returnBook(title);
            } else {
                break;
            }
        }
        sc.close();
    }
}
