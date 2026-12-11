public class Book {
    private String title;
    private String author;
    private String isbn;
    private double price;

    public Book(String title, String author) {
        this(title, author, "Unknown", 0.0);
    }

    public Book(String title, String author, String isbn) {
        this(title, author, isbn, 0.0);
    }

    public Book(String title, String author, String isbn, double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
    }

    public String getBookDetails() {
        return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn + ", Price: " + price;
    }

    public String getBookDetails(String searchIsbn) {
        if (isbn.equals(searchIsbn)) {
            return getBookDetails();
        }
        return "No book found with ISBN " + searchIsbn;
    }
}
