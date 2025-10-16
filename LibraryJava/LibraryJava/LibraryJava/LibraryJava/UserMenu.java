import java.util.Scanner;

public class UserMenu {
    private Scanner input1;
    private Library library;
    private UserFunction studentFunction;
    private DataRetriever dataRetriever;
    private String loginUser;

    public UserMenu(Scanner input1, Library library, UserFunction studentFunction, 
                   DataRetriever dataRetriever, String loginUser) {
        this.input1 = input1;
        this.library = library;
        this.studentFunction = studentFunction;
        this.dataRetriever = dataRetriever;
        this.loginUser = loginUser;
    }

    public void display() {
        boolean studentMenu = false;

        User currentStudent = dataRetriever.findUserById(loginUser);
        if (currentStudent == null) {
            System.out.println("Error: User not found");
            return;
        }

        do {
            System.out.println("============================");
            System.out.println("|         X-Library        |");
            System.out.println("/==========================\\ ");
            System.out.println("| 1. Check Profile         |");
            System.out.println("| 2. Change Password       |");
            System.out.println("| 3. Check Book            |");
            System.out.println("| 4. Log Out               |");
            System.out.println("----------------------------");
            System.out.print("Enter choice: ");
            
            if (input1.hasNextInt()) {
                int choice = input1.nextInt();
                input1.nextLine();
                Main.clearScreen();

                switch (choice) {
                    case 1:
                        library.StudentProfile(loginUser);
                        System.out.println("Press Any Key to Back~");
                        input1.nextLine();
                        break;
                    case 2:
                        System.out.print("NewPassword: ");
                        String newPassword = input1.nextLine();
                        studentFunction.userChangePassword(loginUser, newPassword);
                        Main.waitTwoSec();
                        break;
                    case 3:
                        checkBookMenu(currentStudent);
                        break;
                    case 4:
                        studentMenu = true;
                        break;
                    default:
                        System.out.println("Invalid choice pls Try Again!!");
                        Main.waitTwoSec();
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                input1.nextLine();
            }

            Main.clearScreen();
        } while (!studentMenu);
    }


    private void checkBookMenu(User user) {
        boolean back = false;
        
        do {
            System.out.println("=============================");
            System.out.println("||       Check Book        ||");
            System.out.println("=============================");
            System.out.println("| 1. Check Book Name        |");
            System.out.println("| 2. Book List              |");
            System.out.println("| 3. Back                   |");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");
            
            if (input1.hasNextInt()) {
                int choice = input1.nextInt();
                input1.nextLine();
                Main.clearScreen();
    
                switch (choice) {
                    case 1:
                        user.checkBookByName(input1, dataRetriever);  
                        break;
                    case 2:
                        user.displayBookList(dataRetriever);  
                        input1.nextLine(); 
                        break;
                    case 3:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        Main.waitTwoSec();
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                input1.nextLine();
            }
            
            Main.clearScreen();
        } while (!back);
    }

}
