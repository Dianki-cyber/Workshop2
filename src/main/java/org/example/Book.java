package org.example;
//Here is an outline of what should go in your book class
//There should NOT be any code that deals with menus
//There should NOT be any code that takes in user input
//All this class cares about is book data
//and what to do when the book is checked in or out, that's it

public class Book {
    //properties
    private int idBook;
    private String isbn;
    private String title;
    private boolean isCheckedOut;
    private String checkedOutTo;

    //constructor
    public Book(int idBook, String isbn, String title, boolean isCheckedOut, String checkedOutTo) {
        this.idBook = idBook;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedOut = isCheckedOut;
        this.checkedOutTo = checkedOutTo;
    }

    //getter
    public int getIdBook() {
        return idBook;
    }

    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCheckedOut() {
        return isCheckedOut;
    }

    public void setCheckedOut(boolean checkedOut) {
        isCheckedOut = checkedOut;
    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void setCheckedOutTo(String checkedOutTo) {
        this.checkedOutTo = checkedOutTo;
    }

    //check in and check out methods
    public void checkOut(String name) {
        if (!isCheckedOut) {
            isCheckedOut = true;
            checkedOutTo = name;
            System.out.println("Book successfully checked out. Thank you!");
        } else {
            System.out.println("Sorry, this book is already checked out to " + checkedOutTo);
        }
    }

    public boolean checkIn() {
        if  (isCheckedOut) {
            System.out.println("Successfully is check in ");
            isCheckedOut= false;
            checkedOutTo = "";
            return true;
        } else {
            System.out.println(title + " is not currently checked out.");
            return false;
        }
    }

}


