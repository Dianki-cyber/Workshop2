package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        // Create an array of 20 books
        Book[] books = fillInBooks();

        //You'll need a scanner to take in user input. Make one.
        Scanner scanner = new Scanner(System.in);

        //You'll need a menu. A while(true) loop will be helpful
        boolean running = true;
        while (running) {
            // loops runs until user chooses to exit
            System.out.println("Welcome to the library");
            System.out.println("Here are your options:");
            System.out.println("1) Show available books ");
            System.out.println("2) Show checked out books");
            System.out.println("3) Exit ");

            int choice = scanner.nextInt();
            scanner.nextLine();//input
            String name;

            //Based on what they type, make a switch case to handle it
            switch (choice) {
                case 1:
                    System.out.println("Showing available books");
                    showAvailableBooks(books);
                    System.out.println("Enter your name :");
                    name = scanner.nextLine();
                    System.out.println("\nEnter book ID to check out:");
                    int idBook = scanner.nextInt();
                    scanner.nextLine();


                    for (Book book : books) {
                        if (book.getIdBook() == idBook) {
                            book.checkOut(name);// I call this method from Class Book

                            break;
                        }
                    }

                case 2:
                    System.out.println("\n Checked out books :");
                    showCheckedOutBooks(books);
                    System.out.println("\n Enter 'C' to check in a book or 'X' to go back to the home screen :");
                    String option = scanner.nextLine().toUpperCase();

                    if (option.equals("C")) {
                        System.out.println("Enter the book Id to check in:");
                        int idToCheckIn = scanner.nextInt();
                        scanner.nextLine();
                        boolean foundBook = false;
                        for (Book book : books) {
                            if (book.getIdBook() == idToCheckIn) {
                                foundBook = true;
                                boolean isCheckedIn = book.checkIn();//Use method from book class
                                if(isCheckedIn) {
                                    System.out.println("Book checked in successfully!");
                                }

                                break;
                            }
                        }

                        if (!foundBook) {
                            System.out.println("Book not found");

                        } else if (option.equals("X")) {

                        } else {
                            System.out.println("Returning to home screen...");

                        }
                    }
                    break;


                case 3:
                    System.out.println("Thank you!");
                    running = false;
                    break;
                default:
                    System.out.println("Please type 1,2,3 or 4 ");
            }
        }
    }


    public static void showAvailableBooks(Book[] books) {
        for (int i = 0; i < 20; i++) {
            if (books[i].isCheckedOut() == false) {
                System.out.println(books[i].getIdBook() + ")" + books[i].getTitle());
            }
        }
    }

    // I did this with tutor
    //Use if statements to filter out books that are checkedin/out
    public static void showCheckedOutBooks(Book[] books) {
        for (int i = 0; i < books.length; i++) {
            if (books[i].isCheckedOut()) { //only show books that checked out
                System.out.println(books[i].getIdBook() + ") " + books[i].getTitle() + " - borrowed by: " + books[i].getCheckedOutTo());
            }
        }
    }

    public static Book[] fillInBooks() {
        Book[] books = new Book[20];
        // Fill the array with sample books
        books[0] = new Book(1, "11", "The Whispering Woods", false, "");
        books[1] = new Book(2, "12", "Haunted Shadows", false, "");
        books[2] = new Book(3, "13", "Journey to Mars", false, "");
        books[3] = new Book(4, "14", "The Lost Kingdom", false, "");
        books[4] = new Book(5, "15", "Ghosts of Time", false, "");
        books[5] = new Book(6, "16", "Code of the Dragon", false, "");
        books[6] = new Book(7, "17", "Stars Beyond Reach", false, "");
        books[7] = new Book(8, "18", "The Forgotten Spell", false, "");
        books[8] = new Book(9, "19", "The Silent Planet", false, "");
        books[9] = new Book(10, "20", "Echoes of Darkness", false, "");
        books[10] = new Book(11, "21", "Crystal Hearts", false, "");
        books[11] = new Book(12, "22", "Winds of Fire", false, "");
        books[12] = new Book(13, "23", "The Hollow Sea", false, "");
        books[13] = new Book(14, "24", "The Cyber Mage", false, "");
        books[14] = new Book(15, "25", "Nightmare Code", false, "");
        books[15] = new Book(16, "26", "Secrets of Avalon", false, "");
        books[16] = new Book(17, "27", "Shadow Network", false, "");
        books[17] = new Book(18, "28", "Dreamcatcher’s Curse", false, "");
        books[18] = new Book(19, "29", "Phantom Horizon", false, "");
        books[19] = new Book(20, "30", "The Final Eclipse", false, "");
        return books;
    }

}


