package Workshop;

public class Book {

    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }

    public static void main(String[] args) {

        Book book1 = new Book("Java Programming", "James Gosling", 1995);

        System.out.println(book1);
    }
}