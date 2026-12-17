package labprograms.bookdriver01;

class Book {

    int bookId;
    String bookName;
    String author;
    double price;

    Book() {
        bookId = 101;
        bookName = "blah";
        author = "Malishka";
        price = 3700.0;

    }

    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not assigned";
        this.price = 0.0;
    }

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    void display() {
        System.out.println("bookId : " + bookId);
        System.out.println("bookName : " + bookName);
        System.out.println("author :" + author);
        System.out.println("price : " + price);
        System.out.println("------------------");
    }
}

public class BookDriver {
    public static void main(String[] args) {

        Book b1 = new Book();

        Book b2 = new Book(102, "Java Programming", "James Gosling", 650.50);

        Book b3 = new Book(103, "Python Programming");

        Book b4 = new Book(104, "Effective Java", "Joshua Bloch");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
