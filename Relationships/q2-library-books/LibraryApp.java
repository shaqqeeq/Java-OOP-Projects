public class LibraryApp {
    public static void main(String[] args) {
        Library library = new Library("SLIIT Main Library");

        Book b1 = new Book("978-0134685991", "Effective Java");
        Book b2 = new Book("978-0132350884", "Clean Code");
        Book b3 = new Book("978-0596009205", "Head First Java");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        library.displayLibraryDetails();
    }
}
