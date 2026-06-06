public class Transaction {

    private Student student;
    private Book book;
    private String action;

    public Transaction(Student student,
                       Book book,
                       String action) {

        this.student = student;
        this.book = book;
        this.action = action;
    }

    public Student getStudent() {
        return student;
    }

    public Book getBook() {
        return book;
    }

    public String getAction() {
        return action;
    }

    @Override
    public String toString() {

        return student.getStudentName() +
                " | " +
                book.getTitle() +
                " | " +
                action;
    }
}