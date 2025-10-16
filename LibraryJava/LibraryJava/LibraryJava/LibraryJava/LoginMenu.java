import java.util.Scanner;

public class LoginMenu {

    private Scanner input1;
    private Verification verification;
    private AdminFunction adminFunction;
    private UserFunction studentFunction;
    private BookFunction bookFunction;
    private Library library;
    public String LoginUser;
    private DataRetriever dataRetriever;

    public LoginMenu(Verification verification, AdminFunction adminFunction, UserFunction studentFunction,
            BookFunction bookFunction, Library library, DataRetriever dataRetriever) {
        this.input1 = new Scanner(System.in);
        this.dataRetriever = dataRetriever;
        this.verification = verification;
        this.adminFunction = adminFunction;
        this.studentFunction = studentFunction;
        this.bookFunction = bookFunction;
        this.library = library;
    }

    public LoginMenu(Verification verification, AdminFunction adminFunction) {
        this.input1 = new Scanner(System.in);
        this.verification = verification;
        this.adminFunction = adminFunction;
    }

    // 开始页面
    public void displayLoginMenu() {

        boolean DLM = false;

        do {

            System.out.println("============================");
            System.out.println("|         X-Library        |");
            System.out.println("/==========================\\ ");
            System.out.println("|  1. Login                |");
            System.out.println("|  2. Exit                 |");
            System.out.println("----------------------------");
            System.out.print("Enter choice: ");

            if (input1.hasNextInt()) {
                int choice = input1.nextInt();
                input1.nextLine();

                switch (choice) {
                    case 1:
                        Main.clearScreen();
                        login();
                        break;
                    case 2:
                        System.exit(0);
                        DLM = true;
                    default:
                        System.out.println("Invalid input! Please enter a valid number.");
                        Main.waitTwoSec();
                        Main.clearScreen();
                }

            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                Main.waitOneSec();
                Main.clearScreen();
                input1.nextLine();
            }

        } while (!DLM);
    }
    //

    // UserLogin页面
    private void login() {
        boolean login = false;

        do {
            System.out.println("-----------------------------");
            System.out.println("|           Login           |");
            System.out.println("-----------------------------");

            System.out.print(" Enter ID: ");
            String id = input1.nextLine();

            System.out.print(" Enter password: ");
            String password = input1.nextLine();
            Main.clearScreen();

            if (verification.authenticateSuperAdmin(id, password)) {
                System.out.println();
                System.out.println("   ------------------------------------------");
                System.out.println("   |          Welcome " + id + "            |");
                System.out.println("   ------------------------------------------");
                Main.space();
                Main.waitTwoSec();
                Main.clearScreen();
                LoginUser = id;
                new SuperMenu(input1, adminFunction, studentFunction, bookFunction,
                        library, dataRetriever, LoginUser).display();
                break;

            } else if (verification.authenticateAdmin(id, password)) {
                System.out.println();
                System.out.println("   ------------------------------------------");
                System.out.printf("   |             Welcome %-8s           |", id);
                System.out.println();
                System.out.println("   ------------------------------------------");
                Main.space();
                Main.waitTwoSec();
                Main.clearScreen();
                LoginUser = id;
                new AdminMenu(input1, bookFunction, studentFunction,
                        library, dataRetriever, LoginUser).display();
                break;

            } else if (verification.authenticateUser(id, password)) {
                System.out.println();
                System.out.println("   ------------------------------------------");
                System.out.printf("   |           Welcome %-8s             |", id);
                System.out.println();
                System.out.println("   ------------------------------------------");
                Main.space();
                Main.waitTwoSec();
                Main.clearScreen();
                LoginUser = id;
                new UserMenu(input1, library, studentFunction,
                        dataRetriever, LoginUser).display();
                break;

            } else {
                System.out.println("Error : Login failed!!");
                Main.waitTwoSec();
                Main.clearScreen();
                displayLoginMenu();
                break;
            }
        } while (!login);
    }

}// loginMenu结束