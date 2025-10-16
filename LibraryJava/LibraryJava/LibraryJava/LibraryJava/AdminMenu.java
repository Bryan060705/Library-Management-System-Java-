import java.util.Scanner;

public class AdminMenu {
    private Scanner input1;
    private BookFunction bookFunction;
    private UserFunction studentFunction;
    private Library library;
    private DataRetriever dataRetriever;
    private String loginUser;

    public AdminMenu(Scanner input1, BookFunction bookFunction, UserFunction studentFunction,
                    Library library, DataRetriever dataRetriever, String loginUser) {
        this.input1 = input1;
        this.bookFunction = bookFunction;
        this.studentFunction = studentFunction;
        this.library = library;
        this.dataRetriever = dataRetriever;
        this.loginUser = loginUser;
    }

    public void display() {
        boolean adminMenu = false;

        do {

            System.out.println("============================");
            System.out.println("|         X-Library        |");
            System.out.println("/==========================\\ ");
            System.out.println("| 1.Book Control           |");
            System.out.println("| 2.User Control           |");
            System.out.println("| 3.Library Menu           |");
            System.out.println("| 4.Log Out                |");
            System.out.println("============================");
            System.out.print("Enter your choice: ");

            if (input1.hasNextInt()) {
                
                int choice = input1.nextInt();
                input1.nextLine();
                Main.clearScreen();

                switch (choice) {
                    case 1:
                        bookControlMenu();
                        break;
                    case 2:
                        userControlMenu();
                        break;
                    case 3:
                        libraryMenu();
                        break;
                    case 4:
                        adminMenu = true;
                        break;
                    default:
                        System.out.println("Invalid choice pls Try Again!!");
                        Main.waitTwoSec();
                        Main.clearScreen();
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                Main.clearScreen();
                input1.nextLine();
            }

            Main.clearScreen();
        } while (!adminMenu);
    }

    // 控制书本
    private void bookControlMenu() {
        boolean adminChoice = false;
        do {
            System.out.println("============================");
            System.out.println("||     Book Management    ||");
            System.out.println("/==========================\\");
            System.out.println("| 1. BookList              |");
            System.out.println("| 2. Add Book              |");
            System.out.println("| 3. Change Book ID        |");
            System.out.println("| 4. Change Book Name      |");
            System.out.println("| 5. Delete Book           |");
            System.out.println("| 6. Exit                  |");
            System.out.println("----------------------------");
            System.out.print("Enter your choice: ");
            
            if (input1.hasNextInt()) {
            int choice = input1.nextInt();
            input1.nextLine();
            Main.clearScreen();

            switch (choice) {
                case 1:
                System.out.println("============================");
                System.out.println("|||      Book List       |||");
                System.out.println("============================");
                System.out.println("| 1. All                   |");
                System.out.println("| 2. Novel                 |");
                System.out.println("| 3. Study Material        |");
                System.out.println("| 4. Exam Paper            |");
                System.out.println("| 5. Check Book Name       |");
                System.out.println("----------------------------");
                    System.out.print("Enter your choice: ");

                    if (input1.hasNextInt()) {
                    int select = input1.nextInt();
                    input1.nextLine();

                    if(select == 5){
                            System.out.print("Enter Book Name to search: ");
                            String bookNAME = input1.nextLine().toLowerCase();
                            Main.clearScreen();
                            library.checkBookByName(bookNAME, input1);
                    }else{
                    Main.clearScreen();
                    bookFunction.listBooks(select);
                    System.out.println("Press Any Key to Back~");
                    input1.nextLine();
                    }
                    } else {
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitOneSec();
                        Main.clearScreen();
                        input1.nextLine();
                    }
                    break;

                case 2:
                    System.out.print("NewBookId: ");
                    String newBookId = input1.nextLine();
                    System.out.print("NewBookName: ");
                    String newBookName = input1.nextLine();

                    System.out.print("Enter Quantity: ");
                    if (input1.hasNextInt()) {
                    int quantity = input1.nextInt();
                    input1.nextLine();

                    System.out.println("Select book type:");
                    System.out.println("1. Novel");
                    System.out.println("2. Study Material");
                    System.out.println("3. Exam Paper");
                    System.out.print("Enter choice: ");

                    if (!input1.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a valid number.");
                        input1.nextLine(); // 清除无效输入
                        Main.waitTwoSec();
                        break;
                    }

                    int typeChoice = input1.nextInt();
                    input1.nextLine();

                    if (typeChoice < 1 || typeChoice > 3) {
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitTwoSec();
                        break;
                    }
    
                    // 验证书籍信息
                    if (!bookFunction.validateBook(newBookId, newBookName, quantity)) {
                        Main.waitTwoSec();
                        break;
                    }
    
                    Book newBook = null;
                    switch (typeChoice) {
                        case 1:
                            System.out.print("Enter Literary Genres: ");
                            String literaryGenres = input1.nextLine();
                            System.out.print("Enter Author: ");
                            String author = input1.nextLine();
                            newBook = new Novel(newBookId, newBookName, quantity, literaryGenres, author);
                            break;
                        case 2:
                            System.out.print("Enter Subject Area: ");
                            String subjectArea = input1.nextLine();
                            System.out.print("Enter Material: ");
                            String material = input1.nextLine();
                            newBook = new StudyMaterial(newBookId, newBookName, quantity, subjectArea, material);
                            break;
                        case 3:
                            System.out.print("Enter Subject: ");
                            String subject = input1.nextLine();
                            System.out.print("Enter Grade: ");
                            String grade = input1.nextLine();
                            newBook = new ExamPaper(newBookId, newBookName, quantity, subject, grade);
                            break;
                    }
    
                    if (newBook != null) {
                        bookFunction.addBook(newBook);
                    }
    
                    Main.waitTwoSec();

                    } else {
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitOneSec();
                        Main.clearScreen();
                        input1.nextLine();
                    }
                    break;
                case 3:
                    System.out.print("Current Book ID: ");
                    String currentId = input1.nextLine();
                    System.out.print("New Book ID: ");
                    String newId = input1.nextLine();
                    bookFunction.changeBookId(currentId, newId);
                    Main.waitTwoSec();
                    break;
                case 4:
                    System.out.print("Book ID: ");
                    String bookId = input1.nextLine();
                    System.out.print("New Book Name: ");
                    newBookName = input1.nextLine();
                    bookFunction.changeBookName(bookId, newBookName);
                    Main.waitTwoSec();
                    break;
                case 5:
                    System.out.print("Book ID to delete: ");
                    String deleteBookId = input1.nextLine();
                    if (bookFunction.deleteBook(deleteBookId)) {
                        System.out.println("Confirm delete " + deleteBookId + " ? All related records will be deleted!!");
                        System.out.print("Enter your choice Y/N: ");
                        String YesNo = input1.nextLine();
                        if (YesNo.equalsIgnoreCase("Y")) {
                            bookFunction.confirmDelete(deleteBookId);
                        } else if (YesNo.equalsIgnoreCase("N")) {
                            System.out.println("Delete Cancel!");
                        } else {
                            System.out.println("Invalid choice!");
                        }
                    }
                    Main.waitTwoSec();
                    break;
                case 6:
                    adminChoice = true;
                    break;
            }
            Main.clearScreen();
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                Main.clearScreen();
                input1.nextLine();
            }
        } while (!adminChoice);
    }

    // 控制User
    private void userControlMenu() {
        boolean adminChoice = false;
        do {
            System.out.println("=============================");
            System.out.println("||      User Management    ||");
            System.out.println("/===========================\\");
            System.out.println("| 1. UserList               |");
            System.out.println("| 2. Add User               |");
            System.out.println("| 3. Change User ID         |  ");
            System.out.println("| 4. Change User Password   |");
            System.out.println("| 5. Delete User            |");
            System.out.println("| 6. Exit                   |");
            System.out.println("-----------------------------");
            System.out.print("Enter your choice: ");
            
            if (input1.hasNextInt()) {
            int choice = input1.nextInt();
            input1.nextLine();
            Main.clearScreen();

            switch (choice) {
                case 1:

                    System.out.println("============================");
                    System.out.println("|||      User List       |||");
                    System.out.println("============================");
                    System.out.println("| 1. All                   |");
                    System.out.println("| 2. Student               |");
                    System.out.println("| 3. Teacher               |");
                    System.out.println("----------------------------");
                    System.out.print("Enter your choice: ");
                    
                    if (input1.hasNextInt()) {
                    int select = input1.nextInt();
                    input1.nextLine();
                    
                    studentFunction.listUsers(select);
                    System.out.println("Press Any Key to Back~");
                    input1.nextLine();

                } else {
                    System.out.println("Invalid input! Please enter a valid number.");
                    Main.waitOneSec();
                    Main.clearScreen();
                    input1.nextLine();
                }
                    break;
                    
                    case 2:
                    System.out.print("NewUserID: ");
                    String newStudentId = input1.nextLine();
                    System.out.print("NewUserName: ");
                    String newStudentName = input1.nextLine();
                    System.out.print("NewUserPassword: ");
                    String newStudentPassword = input1.nextLine();
                    System.out.println("Select User:");
                    System.out.println("1. Student");
                    System.out.println("2. Teacher");
                    System.out.print("Enter choice: ");
                    if (input1.hasNextInt()) {
                        int typeChoice = input1.nextInt();
                        input1.nextLine();

                        if (typeChoice == 1) {
                            String userType;
                            userType = "Student";
                            studentFunction.addUser(newStudentId, newStudentName, newStudentPassword, userType);
                            Main.waitTwoSec();
                        } else if (typeChoice == 2) {
                            String userType;
                            userType = "Teacher";
                            studentFunction.addUser(newStudentId, newStudentName, newStudentPassword, userType);
                            Main.waitTwoSec();
                        } else {
                            System.out.println("Invalid choice, Please enter a valid number");
                            Main.waitTwoSec();
                        }
                    } else {
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitOneSec();
                        Main.clearScreen();
                        input1.nextLine();
                    }
                    break;
                case 3:
                    System.out.print("Current User ID: ");
                    String currentId = input1.nextLine();
                    System.out.print("New User ID: ");
                    String newId = input1.nextLine();
                    studentFunction.changeUserId(currentId, newId);
                    Main.waitTwoSec();
                    break;
                case 4:
                    System.out.print("User ID: ");
                    String StudentId = input1.nextLine();
                    System.out.print("New Password: ");
                    newStudentPassword = input1.nextLine();
                    studentFunction.changeUserPassword(StudentId, newStudentPassword);
                    Main.waitTwoSec();
                    break;
                case 5:
                    System.out.print("User ID to delete: ");
                    String deleteStudentId = input1.nextLine();
                    if (studentFunction.deleteUser(deleteStudentId)) {
                        System.out.println("Confirm delete " + deleteStudentId + " ? All related records will be deleted!!");
                        System.out.print("Enter your choice Y/N: ");
                        String YesNo = input1.nextLine();
                        if (YesNo.equalsIgnoreCase("Y")) {
                            studentFunction.confirmDelete(deleteStudentId);
                        } else if (YesNo.equalsIgnoreCase("N")) {
                            System.out.println("Delete Cancel!");
                        } else {
                            System.out.println("Invalid choice!");
                        }
                    }
                    Main.waitTwoSec();
                    break;
                case 6:
                    adminChoice = true;
                    break;
            }
            Main.clearScreen();

            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                Main.clearScreen();
                input1.nextLine();
            }
        } while (!adminChoice);
    }

    // 图书馆系统
    private void libraryMenu() {
        boolean adminChoice = false;
        do {
            System.out.println("==============================");
            System.out.println("||       Library Menu       ||");
            System.out.println("/============================\\");
            System.out.println("| 1. LoanList                |");
            System.out.println("| 2. Check ID                |");
            System.out.println("| 3. BorrowBook              |");
            System.out.println("| 4. ReturnBook              |");
            System.out.println("| 5. Payment                 |");
            System.out.println("| 6. Exit                    |");
            System.out.println("------------------------------");
            System.out.print("Enter your choice: ");
            
            if (input1.hasNextInt()) {
            int choice = input1.nextInt();
            input1.nextLine();
            Main.clearScreen();

            switch (choice) {
                case 1:
                    library.listLoans();
                    System.out.println("Press Any Key to Back~");
                    input1.nextLine();
                    break;
                case 2:
                    System.out.println("1. Book Id");
                    System.out.println("2. Student Id");
                    System.out.print("Enter Your Choice: ");

                    if (input1.hasNextInt()) {
                    int choice2 = input1.nextInt();
                    input1.nextLine();
                    if (choice2 == 1) {
                        System.out.print("Enter Book Id: ");
                        String id = input1.nextLine();
                        Main.clearScreen();
                        library.checkBookId(id);
                        System.out.println("Press Any Key to Back~");
                        input1.nextLine();
                    } else if (choice2 == 2) {
                        System.out.print("Enter User Id: ");
                        String id = input1.nextLine();
                        Main.clearScreen();
                        library.checkStudentId(id);
                        System.out.print("Press Any Key to Back~");
                        input1.nextLine();
                    }
                    else {
                        System.out.print("Invalid input! Please enter a valid number.");
                        Main.waitTwoSec();
                    }

                    } else {
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitOneSec();
                        Main.clearScreen();
                        input1.nextLine();
                    }
                    break;
                case 3:
                    System.out.print("Book Id : ");
                    String BookId = input1.nextLine();
                    System.out.print("User Id : ");
                    String StudentId = input1.nextLine();
                    Admin currentAdmin = dataRetriever.findAdminById(loginUser);
                    if (currentAdmin == null) {
                        System.out.println("Error: Admin not found");
                        return;
                    }
                    library.borrowBook(BookId, StudentId, currentAdmin);
                    Main.waitTwoSec();
                    break;
                case 4:
                    System.out.print("Book ID: ");
                    String returnBookId = input1.nextLine();
                    System.out.print("User ID: ");
                    String returnStudentId = input1.nextLine();
                    library.returnBook(returnBookId, returnStudentId);
                    Main.waitTwoSec();
                    break;
                case 5:
                    System.out.println("1. Payment List");
                    System.out.println("2. Make Payment");
                    System.out.print("Enter your choice: ");

                    if (input1.hasNextInt()) {
                    int paymentChoice = input1.nextInt();
                    input1.nextLine();
                    Main.clearScreen();
                    if (paymentChoice == 1) {
                        library.listPayments();
                        System.out.println("Press Any Key to Back~");
                        input1.nextLine();
                    } else if (paymentChoice == 2) {
                        System.out.print("Book Id : ");
                        String paymentBookId = input1.nextLine();
                        System.out.print("User Id : ");
                        String paymentStudentId = input1.nextLine();
                        if (library.checkPayment(paymentBookId, paymentStudentId)) {
                            System.out.print("Only Cash : RM");
                            int Cash = input1.nextInt();
                            library.makePayment(paymentBookId, paymentStudentId, Cash);
                        }
                    } else {
                        System.out.print("Invalid Choice!!");
                        Main.waitOneSec();
                    }
                    } else {
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitOneSec();
                        Main.clearScreen();
                        input1.nextLine();
                    }
                    break;
                case 6:
                    adminChoice = true;
                    break;
            }
            Main.clearScreen();
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                Main.clearScreen();
                input1.nextLine();
            }
        } while (!adminChoice);
    }
}