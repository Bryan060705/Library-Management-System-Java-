public class Novel extends Book {

    private String literaryGenres;
    private String author;


    
    public Novel(String bookId) {
        super(bookId);
    }

    public Novel(String bookId, String bookName, int quantity, String literaryGenres, String author) {
        super(bookId, bookName, quantity);
        this.literaryGenres = literaryGenres;
        this.author = author;
    }

    public String getLiteraryGenres(){
        return literaryGenres;
    }

    public String getAuthor(){
        return author;
    }

    public void setLiteraryGenres(String literaryGenres){
        this.literaryGenres = literaryGenres;
    }

    public void setLenght(String author){
        this.author = author;
    }

    @Override
    public long getLoanPeriodInMillis() {
        return getLoanPeriod() * 14L; // 2 weeks
    }

    @Override
    public double calculateFine(long daysOverdue) {
        return daysOverdue * 3.0; // RM3 per day
    }

    @Override
    public double getMaxFine() {
        return 50.0; // Max fine RM50
    }

    @Override
    public String getCategory() {
        return "Novel";
    }


    //没有用的
    @Override
    public String getSubjectArea() {
        return "N/A";
    }

    @Override
    public String getMaterial() {
        return "N/A";
    }

    public String getSubject() {
        return "N/A";
    }

    public String getType() {
        return "N/A";
    }


}
