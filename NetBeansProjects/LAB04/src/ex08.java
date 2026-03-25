/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */

class Book {
    public String title;
    public String author;
    public String publisher;
    public int yearPublished;
    public double price;
    public boolean isAvailable;

    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
        System.out.println("Year Published: " + yearPublished);
        System.out.println("Price: $" + price);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public void markAsUnavailable() {
        this.isAvailable = false;
    }

    public void markAsAvailable() {
        this.isAvailable = true;
    }

    public boolean isPublishedAfter(int year) {
        return year < this.yearPublished;
    }
}

class Library {
    public String libraryName;
    public Book book1;
    public Book book2;
    public Book book3;

    public void addBook(Book book, int slot) {
        if (slot == 1) book1 = book;
        else if (slot == 2) book2 = book;
        else if (slot == 3) book3 = book;
    }

    public void removeBook(int slot) {
        if (slot == 1) book1 = null;
        else if (slot == 2) book2 = null;
        else if (slot == 3) book3 = null;
    }

    public void printLibraryDetails() {
    System.out.println("Library: " + libraryName);
    System.out.println();

    printBookDetails(book1);
    System.out.println();

    printBookDetails(book2);
    System.out.println();

    printBookDetails(book3);
}


    public void checkBookAvailability(int slot) {
        Book b = getBookBySlot(slot);
        if (b != null) {
            System.out.println(b.title + " is available.");
        } else {
            System.out.println("Book in slot " + slot + " is not available.");
        }
    }

    public void updateBookPrice(int slot, double newPrice) {
        Book b = getBookBySlot(slot);
        if (b != null) {
            b.updatePrice(newPrice);
            System.out.println("Updated price of " + b.title + " to $" + newPrice + ".");
        } else {
            System.out.println("No book in this slot.");
        }
    }

    public void printBookDetails(Book book) {
    if (book != null) {
        book.printDetails();
    } else {
        System.out.println("No book in this slot.");
    }
}


    private Book getBookBySlot(int slot) {
        if (slot == 1) return book1;
        if (slot == 2) return book2;
        if (slot == 3) return book3;
        return null;
    }
}


public class ex08 {
    public static void main(String[] args) {
        Book book1 = new Book();
        book1.title = "Java Programming";
        book1.price = 450;
        book1.publisher = "Head First";
        book1.yearPublished = 2006;
        book1.isAvailable = false;
        book1.author = "John Smith";

        Book book2 = new Book();
        book2.title = "Python Programming";
        book2.price = 225;
        book2.publisher = "KM";
        book2.yearPublished = 2020;
        book2.isAvailable = true;
        book2.author = "Elon Potter";

        Library lib = new Library();
        lib.libraryName = "IT Library";
        lib.addBook(book2, 1);
        lib.addBook(book1, 3);

        lib.updateBookPrice(2, 1000);
        lib.updateBookPrice(3, 320);

        lib.printLibraryDetails();
    }
}
