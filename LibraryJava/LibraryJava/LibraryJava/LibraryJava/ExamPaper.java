public class ExamPaper extends Book {

    private String subject;
    private String type;

    public ExamPaper(String bookId) {
        super(bookId);
    }

    public ExamPaper(String bookId, String bookName, int quantity, String subject, String type) {
        super(bookId, bookName, quantity);
        this.subject = subject;
        this.type = type;
    }

    public String getSubject() {
        return subject;
    }

    public String getType() {
        return type;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public long getLoanPeriodInMillis() {
        return getLoanPeriod() * 7L; // 1 week
    }

    @Override
    public double calculateFine(long daysOverdue) {
        return daysOverdue * 1.0; // RM1 per day
    }

    @Override
    public double getMaxFine() {
        return 30.0; // Max fine RM30
    }

    @Override
    public String getCategory() {
        return "Past Year Paper";
    }


    //没有用的
    @Override
    public String getLiteraryGenres() {
        return "N/A";
    }

    @Override
    public String getAuthor() {
        return "N/A";
    }

    @Override
    public String getSubjectArea() {
        return "N/A";
    }

    @Override
    public String getMaterial() {
        return "N/A";
    }
}