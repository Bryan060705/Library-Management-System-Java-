import java.util.Scanner;

public class User {
    protected String userId;
    protected String userName;
    protected String userPassword;
    protected String userType; 

    public User() {
    }

    public User(String userId) {
        this.userId = userId;
    }

    public User(String userId, String userPassword) {
        this.userId = userId;
        this.userPassword = userPassword;
    }

    public User(String userId, String userName, String userPassword, String userType) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userType = userType;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public int getMaxBooksAllowed() {
        return 0; //基础借书
    }
    
    public void checkBookByName(Scanner input1, DataRetriever dataRetriever) {
        System.out.println("This user type cannot check books.");
        input1.nextLine();
    }

    public void displayBookList(DataRetriever dataRetriever) {
        System.out.println("This user type cannot view book lists.");
    }
    
}
