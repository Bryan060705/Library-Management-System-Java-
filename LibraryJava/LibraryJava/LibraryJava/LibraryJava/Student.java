import java.util.Scanner;

public class Student extends User {
    public Student() {
        super();
        this.userType = "Student";
    }

    public Student(String userId) {
        super(userId);
        this.userType = "Student";
    }

    public Student(String userId, String userPassword) {
        super(userId, userPassword);
        this.userType = "Student";
    }

    public Student(String userId, String userName, String userPassword) {
        super(userId, userName, userPassword, "Student");
    }

    @Override
    public int getMaxBooksAllowed() {
        return 3; // 最多可以借3本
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
        System.out.println("-----------------------------------------------------------");
        System.out.println("| No | Book ID |  Book Name  |      Category      | Stock |");
        System.out.println(" ---------------------------------------------------------");

        for (Book book : dataRetriever.getBooks()) {
            if (book.getBookName().toLowerCase().contains(bookName) && !(book instanceof ExamPaper)) {
                ++i;
                System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-5d |\n",
                        i,
                        book.getBookId(),
                        book.getBookName(),
                        book.getCategory(),
                        book.getQuantity());
                found = true;
            }
        }


        if (!found) {
            System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-5d |\n", i,"---", "---", "---", 0);
        }

        System.out.println("-----------------------------------------------------------");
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
            if (!(book instanceof ExamPaper)) {
                ++i;
                System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-5d |\n",
                        i,
                        book.getBookId(),
                        book.getBookName(),
                        book.getCategory(),
                        book.getQuantity());
            }
        }

        System.out.println("-----------------------------------------------------------");
        System.out.println("Press Any Key to Back~");
    }
}
