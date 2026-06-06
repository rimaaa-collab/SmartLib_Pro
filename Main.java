import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LibraryManager libraryManager =
                new LibraryManager();

        FileManager fileManager =
                new FileManager();

        int nextBookId = 104;

        while (true) {

            System.out.println(
                    "\n===== SMARTLIB PRO =====");

            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Search Book By ID");
            System.out.println("4. Search Book By Title");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Transaction History");
            System.out.println("8. Library Analytics");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    libraryManager.viewBooks();
                    break;

                case 2:

                    System.out.print("Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    Book newBook =
                            new Book(
                                    nextBookId++,
                                    title,
                                    author,
                                    category,
                                    true);

                    libraryManager.addBook(newBook);

                    System.out.println(
                            "Book Added Successfully ✅");

                    break;

                case 3:

                    System.out.print(
                            "Enter Book ID: ");

                    int searchId =
                            sc.nextInt();

                    Book foundBook =
                            libraryManager
                                    .searchBook(searchId);

                    if (foundBook != null) {

                        System.out.println(foundBook);

                    } else {

                        System.out.println(
                                "Book Not Found ❌");
                    }

                    break;

                case 4:

                    System.out.print(
                            "Enter Book Title: ");

                    String searchTitle =
                            sc.nextLine();

                    Book titleBook =
                            libraryManager
                                    .searchBookByTitle(
                                            searchTitle);

                    if (titleBook != null) {

                        System.out.println(titleBook);

                    } else {

                        System.out.println(
                                "Book Not Found ❌");
                    }

                    break;

                case 5:

                    System.out.print(
                            "Student ID: ");

                    int studentId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Student Name: ");

                    String studentName =
                            sc.nextLine();

                    System.out.print(
                            "Book ID: ");

                    int issueBookId =
                            sc.nextInt();

                    Student student =
                            new Student(
                                    studentId,
                                    studentName);

                    Book issueBook =
                            libraryManager
                                    .searchBook(
                                            issueBookId);

                    if (issueBook != null) {

                        libraryManager.issueBook(
                                student,
                                issueBook);

                        fileManager.saveTransaction(
                                new Transaction(
                                        student,
                                        issueBook,
                                        "ISSUED"));

                    } else {

                        System.out.println(
                                "Book Not Found ❌");
                    }

                    break;

                case 6:

                    System.out.print(
                            "Student ID: ");

                    int returnStudentId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Student Name: ");

                    String returnStudentName =
                            sc.nextLine();

                    System.out.print(
                            "Book ID: ");

                    int returnBookId =
                            sc.nextInt();

                    Student returnStudent =
                            new Student(
                                    returnStudentId,
                                    returnStudentName);

                    Book returnBook =
                            libraryManager
                                    .searchBook(
                                            returnBookId);

                    if (returnBook != null) {

                        libraryManager.returnBook(
                                returnStudent,
                                returnBook);

                        fileManager.saveTransaction(
                                new Transaction(
                                        returnStudent,
                                        returnBook,
                                        "RETURNED"));

                    } else {

                        System.out.println(
                                "Book Not Found ❌");
                    }

                    break;

                case 7:

                    libraryManager
                            .viewTransactions();

                    break;

                case 8:

                    int totalBooks =
                            libraryManager
                                    .getBooks()
                                    .size();

                    int availableBooks = 0;

                    for (Book book :
                            libraryManager
                                    .getBooks()) {

                        if (book.isAvailable()) {

                            availableBooks++;
                        }
                    }

                    System.out.println(
                            "\n===== LIBRARY ANALYTICS =====");

                    System.out.println(
                            "Total Books: "
                                    + totalBooks);

                    System.out.println(
                            "Available Books: "
                                    + availableBooks);

                    System.out.println(
                            "Issued Books: "
                                    + (totalBooks
                                    - availableBooks));

                    System.out.println(
                            "Total Transactions: "
                                    + libraryManager
                                    .getTransactions()
                                    .size());

                    break;

                case 9:

                    System.out.println(
                            "Thank you for using SmartLib Pro 📚");

                    sc.close();
                    return;

                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}