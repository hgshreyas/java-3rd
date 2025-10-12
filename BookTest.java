class Book {
    String title;
    String author;
    double price;

    
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
        System.out.println("Default Constructor called:");
        display();
    }

    
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        price = 0.0;
        System.out.println("Constructor with title and author called:");
        display();
    }

    
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        System.out.println("Constructor with title, author, and price called:");
        display();
    }


    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

public class BookTest {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("1984", "George Orwell");
        Book b3 = new Book("To Kill a Mockingbird", "Harper Lee", 15.99);
    }
}