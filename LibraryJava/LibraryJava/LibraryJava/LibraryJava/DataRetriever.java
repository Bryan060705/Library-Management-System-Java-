import java.util.ArrayList;

public class DataRetriever {
    private ArrayList<User> users;
    private ArrayList<Admin> admins;
    private ArrayList<Book> books;
    private ArrayList<LoanRecord> loanRecords;
    private ArrayList<Payment> payments;

    public DataRetriever() {
        users = new ArrayList<>();
        admins = new ArrayList<>();
        books = new ArrayList<>();
        loanRecords = new ArrayList<>();

        admins.add(new Admin("Library001", "Abc123"));
        admins.add(new Admin("A001", "Abc123"));

        users.add(new Student("S001", "Haha", "abc123"));
        users.add(new Student("S002", "John", "abc123"));
        users.add(new Student("S003", "Sally", "abc123"));
        users.add(new Student("S004", "David", "abc123"));
        users.add(new Teacher("T001", "Mr. Smith", "abc123"));
        users.add(new Teacher("T002", "Ms. Johnson", "abc123"));

        books.add(new Novel("B001", "ABC", 10, "Fantasy", "J.K. Rowling"));
        books.add(new StudyMaterial("B002", "CDE", 5, "Physics", "Textbook"));
        books.add(new Novel("B003", "DEF",3, "Science Fiction", "George Orwell"));
        books.add(new ExamPaper("E001", "DFTY1S1",20, "Mathematics", "Midterm"));

        loanRecords.add(new LoanRecord("B001", "S001", "A001", "2025-02-23",this));
        loanRecords.add(new LoanRecord("B002", "S002", "A001", "2024-01-01",this));

        payments = new ArrayList<>();
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Admin> getAdmins() {
        return admins;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<LoanRecord> getLoanRecords() {
        return loanRecords;
    }

    public ArrayList<Payment> getPayments() {
        return payments;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public double getTotalFinesCollected() {
        double total = 0.0;
        for (Payment payment : payments) {
            total += payment.getAmount();
        }
        return total;
    }

    // 加Arraylist
    public void addLoanRecord(LoanRecord record) {
        loanRecords.add(record);
    }

    // 检查ArrayList有没有那些ID
    public Admin findAdminById(String id) {
        for (Admin admin : admins) {
            if (admin.getAdminId().equals(id)) {
                return admin;
            }
        }
        return null;
    }

    public User findUserById(String id) {
        for (User user : users) {
            if (user.getUserId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public Book findBookById(String id) {
        for (Book book : books) {
            if (book.getBookId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    public LoanRecord findActiveLoan(String bookId, String userId) {
        for (LoanRecord loan : loanRecords) {
            if (loan.getBook().getBookId().equals(bookId) &&
                    loan.getUser().getUserId().equals(userId) &&
                    loan.getReturnDate() == null) {
                return loan;
            }
        }
        return null;
    }
}