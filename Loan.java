public class Loan {

        private Book book;
        private User user;
    private String title;
    private String author;
    private Integer id;
    private String currentuser;

    public Loan(String title, String author, int id, String current) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.currentuser = current;
    }

        public Book getBook(Book id) { return id; }
        public User getUser(User currentUser) { return currentUser; }


    @Override
    public String toString() {
        return "Loan " + id + ": " + book.getTitle() +
                " borrowed by " + user.getName(user);
    }

}
