import java.util.Scanner;

public class Teacher extends User {
    public Teacher() {
        super();
        this.userType = "Teacher";
    }

    public Teacher(String userId) {
        super(userId);
        this.userType = "Teacher";
    }

    public Teacher(String userId, String userPassword) {
        super(userId, userPassword);
        this.userType = "Teacher";
    }

    public Teacher(String userId, String userName, String userPassword) {
        super(userId, userName, userPassword, "Teacher");
    }

    @Override
    public int getMaxBooksAllowed() {
        return 5; // 最多借5本
    }

    @Override
    public void checkBookByName(Scanner input1, DataRetriever dataRetriever) {
        System.out.print("Enter Book Name to search: ");
        String bookName = input1.nextLine().toLowerCase();

        // 检查是不是空的
    if (bookName.isEmpty()) {
        System.out.println("Error: Book name cannot be empty!");
        System.out.println("Press Any Key to Back~");
        input1.nextLine();
        return;
    }

        boolean found = false;
        int i = 0;

        System.out.println("Search Results:");
        System.out.println("-----------------------------------------------------------------------------------------------------");
        System.out.println("| No | Book ID |  Book Name  |      Category      |   Subject/Genre   |     Type/Author     | Stock |");
        System.out.println(" --------------------------------------------------------------------------------------------------- ");

        for (Book book : dataRetriever.getBooks()) {
            if (book.getBookName().toLowerCase().contains(bookName)) {
                ++i;
                if (book instanceof ExamPaper) {
                    ExamPaper examPaper = (ExamPaper) book;
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            examPaper.getSubject(),
                            examPaper.getType(),
                            book.getQuantity());
                } else if (book instanceof Novel) {
                    Novel novel = (Novel) book;
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            novel.getLiteraryGenres(),
                            novel.getAuthor(),
                            book.getQuantity());
                } else if (book instanceof StudyMaterial) {
                    StudyMaterial material = (StudyMaterial) book;
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            material.getSubjectArea(),
                            material.getMaterial(),
                            book.getQuantity());
                } else {
                    // 普通书籍
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-18s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            "N/A",
                            "N/A",
                            book.getQuantity());
                }
                found = true;
            }
        }

        if (found) {
            System.out.println(" --------------------------------------------------------------------------------------------------- ");
        }

        if (!found) {
            System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n", i,"---", "---", "---", "---", "---", "---", 0);
            System.out.println(" --------------------------------------------------------------------------------------------------- ");
        }

        System.out.println("Press Any Key to Back~");
        input1.nextLine();
    }

    @Override
    public void displayBookList(DataRetriever dataRetriever) {
        System.out.println("-----------------------------------------------------------");
        System.out.println("| No | Book ID |  Book Name  |      Category      | Stock |");
        System.out.println(" --------------------------------------------------------- ");

        int i = 0;

        for (Book book : dataRetriever.getBooks()) {
            System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-5d |\n",
                    ++i,
                    book.getBookId(),
                    book.getBookName(),
                    book.getCategory(),
                    book.getQuantity());
        }

        System.out.println(" --------------------------------------------------------- ");
        System.out.println("Press Any Key to Back~");
    }

}