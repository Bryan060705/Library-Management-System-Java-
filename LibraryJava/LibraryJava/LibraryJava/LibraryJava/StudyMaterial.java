public class StudyMaterial extends Book {

    private String subjectArea;
    private String material;

    public StudyMaterial(String bookId) {
        super(bookId);
    }

    public StudyMaterial(String bookId, String bookName, int quantity, String subjectArea, String material) {
        super(bookId, bookName, quantity);
        this.subjectArea = subjectArea;
        this.material = material;
    }

    public String getSubjectArea(){
        return subjectArea;
    }

    public String getMaterial(){
        return material;
    }

    @Override
    public long getLoanPeriodInMillis() {
        return getLoanPeriod() * 30L; // 1 month
    }

    @Override
    public double calculateFine(long daysOverdue) {
        return daysOverdue * 3.0; // RM3 per day
    }

    @Override
    public double getMaxFine() {
        return 99.0; // Max fine RM99
    }

    @Override
    public String getCategory() {
        return "Study Material";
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

    public String getSubject() {
        return "N/A";
    }

    public String getType() {
        return "N/A";
    }
}
