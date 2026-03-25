/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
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
