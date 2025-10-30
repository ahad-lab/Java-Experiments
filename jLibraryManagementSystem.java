import java.io.*;
import java.util.*; 

class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author;
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>(); 

    void addBook(String title, String author) { 
        books.add(new Book(title, author)); 
        System.out.println("Book added successfully."); 
    } 

    void viewBooks() { 
        if (books.isEmpty()) { 
            System.out.println("No books in the library."); 
        } else { 
            System.out.println("Library contains:"); 
            for (Book book : books) { 
                System.out.println(" - " + book); 
            } 
        } 
    }

    @SuppressWarnings("unchecked")
    void saveBooksToFile(String filename) { 
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) { 
            out.writeObject(books); 
            System.out.println("Books saved to file successfully."); 
        } catch (IOException e) { 
            System.out.println("Error saving to file: " + e.getMessage()); 
        } 
    }

    @SuppressWarnings("unchecked")
    void loadBooksFromFile(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            books = (ArrayList<Book>) in.readObject();
            System.out.println("Books loaded from file successfully.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading from file: " + e.getMessage());
        }
    }
}

class BackgroundTask extends Thread { 
    public void run() { 
        while (true) { 
            try { 
                Thread.sleep(50000); // Runs every 10 seconds 
                System.out.println("[BackgroundTask] Reminder: Don't forget to save your library!"); 
            } catch (InterruptedException e) { 
                System.out.println("[BackgroundTask] Interrupted."); 
            } 
        } 
    } 
} 

public class LibraryManagementSystem { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        Library library = new Library(); 
        // Start background thread
        BackgroundTask bgTask = new BackgroundTask(); 
        bgTask.setDaemon(true); // Daemon so it wil stop when main thread ends
        bgTask.start(); 

        while (true) { 
            System.out.println("\n--- Library Menu ---"); 
            System.out.println("1. Add a book"); 
            System.out.println("2. View books"); 
            System.out.println("3. Save books to file"); 
            System.out.println("4. Load books from file"); 
            System.out.println("5. Exit"); 
            System.out.print("Choose an option (1-5): "); 
            
            String filename = "library.dat"; // file to save/load books
            String choice = sc.nextLine(); 
            switch (choice) { 
                case "1": 
                    System.out.print("Enter book title: "); 
                    String title = sc.nextLine(); 
                    System.out.print("Enter author: "); 
                    String author = sc.nextLine(); 
                    library.addBook(title, author); 
                    break; 
 
                case "2": 
                    library.viewBooks(); 
                    break; 
 
                case "3": 
                    library.saveBooksToFile(filename); 
                    break; 
 
                case "4": 
                    library.loadBooksFromFile(filename); 
                    break; 
 
                case "5": 
                    System.out.println("Exiting program. Goodbye!"); 
                    return; 
 
                default: 
                    System.out.println("Invalid choice. Please try again."); 
            } 
        } 
    } 
}


/*
WAP that implements a Library Management System with the following features: 
    - OOP: Create a Book class with attributes title and author, Implement 
    a Library class that manages a collection of books. 
    - File Handling: Implement methods in the Library class to save 
    and load books using serialization. 
    - Exception Handling: Handle exceptions in file operations using 
    try-catch blocks. 
    - Multithreading: Implement a background task using multithreading 
    that runs parallel to user operations. 
    - User Interaction: Provide a menu-driven interface where users can: 
        o Add a book (by entering title and author). 
        o View the list of books. 
        o Save the book list to a file. 
        o Load the book list from a file. 
        o Exit the program.
*/