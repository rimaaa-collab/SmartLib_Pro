import java.util.ArrayList;

public class LibraryManager {

    private ArrayList<Book> books;
    private ArrayList<Transaction> transactions;

    public LibraryManager() {

        books = new ArrayList<>();
        transactions = new ArrayList<>();

        books.add(new Book(
                101,
                "Java Programming",
                "James Gosling",
                "Programming",
                true));

        books.add(new Book(
                102,
                "Data Structures",
                "Mark Allen",
                "Computer Science",
                true));

        books.add(new Book(
                103,
                "Database Systems",
                "Korth",
                "Database",
                true));
    }

    public void viewBooks() {

        System.out.println(
                "\n===== LIBRARY BOOKS =====");

        for (Book book : books) {

            System.out.println(book);
        }
    }

    public void addBook(Book book) {

        books.add(book);
    }

    public Book searchBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {

                return book;
            }
        }

        return null;
    }

    public Book searchBookByTitle(String title) {

        for (Book book : books) {

            if (book.getTitle()
                    .equalsIgnoreCase(title)) {

                return book;
            }
        }

        return null;
    }

    public void issueBook(Student student,
                          Book book) {

        if (book.isAvailable()) {

            book.setAvailable(false);

            transactions.add(
                    new Transaction(
                            student,
                            book,
                            "ISSUED"));

            System.out.println(
                    "Book Issued Successfully ✅");
        }

        else {

            System.out.println(
                    "Book Not Available ❌");
        }
    }

    public void returnBook(Student student,
                           Book book) {

        book.setAvailable(true);

        transactions.add(
                new Transaction(
                        student,
                        book,
                        "RETURNED"));

        System.out.println(
                "Book Returned Successfully ✅");
    }

    public void viewTransactions() {

        System.out.println(
                "\n===== TRANSACTION HISTORY =====");

        for (Transaction transaction :
                transactions) {

            System.out.println(transaction);
        }
    }

    public ArrayList<Book> getBooks() {

        return books;
    }

    public ArrayList<Transaction> getTransactions() {

        return transactions;
    }
}