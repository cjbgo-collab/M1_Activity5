
/*
 * 1. Upon application start, ask user to create one User
 * 2. Create one Library object
 * 3. Initialize 5 Book objects and add it to all Library slots
 * 4. Display options:
 *
 * - [1] Display All Books
 * - [2] Display Available Books
 * - [3] Display All Borrowed Books
 * - [4] Borrow Book
 * - [5] Return Book
 * - [6] Exit
 *
 * - user selects the number of the option
 * ===============================================
 *
 *	 [1] Display All Books
 * - Display all Books (ID, Title and Author) regardless if there is a Loan existing for that Book.
 *
 *   [2] Display Available Books
 * - Display Books that do not have a Loan slot
 *
 *   [3] Display All Borrowed Books
 * - Display Books that have a Loan equivalent.
 * - Display the Book title and the User name of borrower
 *
 *	 [4] Borrow Book
 * - Displays all available books and User selects what book to borrow
 * - Create a Loan object, set Loan id set Book and set User to current user
 *
 * 	 [5] Return Book
 * - Display all Loans, user selects the Loan and removes that from the slot
 *
 *   [6] Exit
 * - Stops the program
 * */
import java.util.*;


public class LibraryApplication {
    private User user = new User();
    private Library library = new Library();;
    Scanner sc = new Scanner(System.in);
    int choice;
    int borrow;
    int index = 0;

    // Main Application Logic, call this in your Main.java
    public void start() {
        // initial user creation
        System.out.println("WELCOME TO THE LIBRARY APPLICATION SYSTEM");
        System.out.print("Kindly input your Name: ");
        String name = sc.next();
        System.out.println("WELCOME TO THE LIBRARY APPLICATION SYSTEM " + name);
        user.setName(name);
        // initial library creation

        library.addBook( new Book("The Power of Habit", "Charles Duhigg", 300),0);
        library.addBook( new Book("The Alchemist", "Paulo Coelho", 301), 1);
        library.addBook( new Book( "Atomic Habits", "James Clear", 302),2);
        library.addBook( new Book("Think Like a Monk", "Jay Shetty", 303),3);
        library.addBook( new Book( "The 7 Habits of Highly Effective People", "Stephen Covey", 304),4);



        do {
            System.out.println("\n========= MENU =========");
            System.out.println("[1] Display All Books");
            System.out.println("[2] Display Available Books");
            System.out.println("[3] Display All Borrowed Books");
            System.out.println("[4] Borrow Book");
            System.out.println("[5] Return Book");
            System.out.println("[6] Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;

                case 2:

                break;

                case 3:
                    library.displayAvailableOrAllBooks();
                    break;
                case 4:
                    library.displayAllBooks();
                    System.out.print("Choose ID of want to borrow: ");
                    borrow = sc.nextInt();
                    Book foundBook = library.getBookById(borrow);
                    if (foundBook != null) {
                        System.out.println("ID: " + borrow);
                        System.out.println("Title: " + foundBook.getTitle());
                        System.out.println("Author: " + foundBook.getAuthor());
                        library.addLoan( new Loan(foundBook.getTitle(), foundBook.getAuthor(), borrow,name),index);
                        System.out.println(name + " borrowed: " + foundBook.getTitle());
                           }
                    else {
                        System.out.println("Book ID not found ");
                    }
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 6); // loop until user chooses exit
    }
    }

