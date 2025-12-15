public class Book {
    private String title;
    private String author;
    private Integer id;

    public Book(String title, String author, int id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }


    @Override
    public String toString() {
        return " ID: " + id + " Title " + title + " Author by " + author;
    }
}