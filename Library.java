class Library {
    private Book[] books = new Book[5];
    private Loan[] loans = new Loan[5];


    public void addBook(Book book, int index) {
        books[index] = book;
    }

    public void addLoan(Loan loan, int index) {
        loans[index] = loan;
    }

    public void displayAllBooks() {
        System.out.println("=== Library All Books ===");
        for (Book b : books) {
            if (b != null) {
                System.out.println(b);
            }
        }
    }

    private boolean hasBorrowedBooks() {
        for (Loan loan : loans) {
            if (loan != null) {
                return true;
            }
        }
        return false;
    }

    public void displayAvailableOrAllBooks() {

        boolean borrowedExists = hasBorrowedBooks();

        if (!borrowedExists) {
            System.out.println("No books borrowed yet. Showing ALL books:");
            return;
        }

        // If we reach here = at least 1 book is borrowed
        System.out.println("Some books are borrowed. Showing AVAILABLE books only:");

        for (Book b : books) {
            if (b != null && !isBookBorrowed(b)) {
                System.out.println(
                        "ID: " + b.getId() +
                                " | Title: " + b.getTitle() +
                                " | Author: " + b.getAuthor()
                );
            }
        }
    }

    public boolean isBookBorrowed(Book b) {
        return false;
    }

    public Book getBookById(int borrow) {
        return null;
    }
}
