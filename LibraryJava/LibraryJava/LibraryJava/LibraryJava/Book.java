public abstract class Book {
    private String bookId;
    private String bookName;
    private int loanPeriod = 24 * 60 * 60 * 1000;
    private int quantity;

    public Book(String bookId) {
        this.bookId = bookId;
    }

    public Book(String bookId, String bookName, int quantity) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.quantity = quantity;
    }

    public String getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getLoanPeriod(){
        return loanPeriod;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String toString() {
        return String.format("%-7s | %-11s", bookId, bookName);
    }

    // 这些是Child Class的Abstract methods
    public abstract long getLoanPeriodInMillis();

    public abstract double calculateFine(long daysOverdue);

    public abstract double getMaxFine();

    public abstract String getCategory();

    public abstract String getLiteraryGenres();

    public abstract String getAuthor();

    public abstract String getSubjectArea();

    public abstract String getMaterial();

    public abstract String getSubject();

    public abstract String getType();
}