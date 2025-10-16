import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoanRecord {
    private User user; 
    private Book book;
    private Admin admin;
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;
    private double fineAmount;

    public LoanRecord(Book book, User user, Admin admin) {
        this.book = book;
        this.user = user;
        this.admin = admin;
        this.borrowDate = new Date();
        this.dueDate = new Date(borrowDate.getTime() + book.getLoanPeriodInMillis());
        this.returnDate = null;
        this.fineAmount = 0.0;
    }

    public LoanRecord(String bookId, String userId, String adminId, String borrowDateStr, DataRetriever dataRetriever) {
        this.book = dataRetriever.findBookById(bookId);
        this.user = dataRetriever.findUserById(userId);
        this.admin = dataRetriever.findAdminById(adminId);

        if (this.book == null || this.user == null || this.admin == null) {
            throw new IllegalArgumentException("Book, User, or Admin not found");
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            this.borrowDate = sdf.parse(borrowDateStr);
            this.dueDate = new Date(borrowDate.getTime() + book.getLoanPeriodInMillis());
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format", e);
        }
        this.returnDate = null;
        this.fineAmount = 0.0;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public Admin getAdmin() {
        return admin;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public double getFineAmount() {
        if (returnDate == null && isOverdue()) {
            long diff = new Date().getTime() - dueDate.getTime();
            long daysOverdue = diff / (1000 * 60 * 60 * 24);
            double fine = book.calculateFine(daysOverdue);
            return Math.min(fine, book.getMaxFine());
        }
        return fineAmount;
    }

    public boolean isOverdue() {
        return (returnDate == null && new Date().after(dueDate));
    }

    public void returnBook() {
        if (returnDate == null) {
            this.returnDate = new Date();
            calculateFine();
            book.setQuantity(book.getQuantity() + 1);
        }
    }

    private void calculateFine() {
        if (returnDate != null && returnDate.after(dueDate)) {
            long diff = returnDate.getTime() - dueDate.getTime();
            long daysOverdue = diff / (1000 * 60 * 60 * 24);
            this.fineAmount = book.calculateFine(daysOverdue);
            this.fineAmount = Math.min(this.fineAmount, book.getMaxFine());
        }
    }

    public boolean canBorrowAgain() {
        return (returnDate != null);
    }

    public void resetBorrowDate() {
        Date fineDate = new Date();
        this.dueDate = new Date(fineDate.getTime()+ (1L * 24 * 60 * 60 * 1000)); 
        this.returnDate = null;
        this.fineAmount = 0.0;
    }
}