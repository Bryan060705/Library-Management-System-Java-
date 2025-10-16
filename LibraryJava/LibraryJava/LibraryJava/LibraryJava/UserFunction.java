import java.util.ArrayList;
import java.util.Scanner;

public class UserFunction {
    private DataRetriever dataRetriever;
    public Scanner input1;

    public UserFunction(DataRetriever dataRetriever) {
        this.dataRetriever = dataRetriever;
    }

    //加学生和老师
    public void addUser(String userId, String userName, String userPassword, String userType) {
        if (userId == null || userId.trim().isEmpty()) {
            System.out.println("Error: User ID cannot be empty");
            return;
        }
        
        if (userName == null || userName.trim().isEmpty()) {
            System.out.println("Error: User Name cannot be empty");
            return;
        }

        if (userPassword == null || userPassword.trim().isEmpty()) {
            System.out.println("Error: User Password cannot be empty");
            return;
        }

        if (dataRetriever.findUserById(userId) != null) {
            System.out.println("Error: User ID already exists");
            return;
        }

        if (userType.equalsIgnoreCase("student")) {
            dataRetriever.getUsers().add(new Student(userId, userName, userPassword));
        } else if (userType.equalsIgnoreCase("teacher")) {
            dataRetriever.getUsers().add(new Teacher(userId, userName, userPassword));
        } else {
            System.out.println("Error: Invalid user type");
            return;
        }
        System.out.println("User added successfully!");
    }

    // 换 User ID
    public void changeUserId(String oldId, String newId) {
        if (newId == null || newId.trim().isEmpty()) {
            System.out.println("Error: User ID cannot be empty");
            return;
        }

        User user = dataRetriever.findUserById(oldId);
        if (user == null) {
            System.out.println("Error: User not found");
            return;
        }
        if (dataRetriever.findUserById(newId) != null) {
            System.out.println("Error: New ID already exists");
            return;
        }
        user.setUserId(newId);
        System.out.println("User ID changed successfully!");
    }

    // 换 User password (admin)
    public void changeUserPassword(String userId, String newPassword) {
        if (newPassword == null || newPassword.trim().isEmpty()) {
            System.out.println("Error: User Password cannot be empty");
            return;
        }

        User user = dataRetriever.findUserById(userId);
        if (user == null) {
            System.out.println("Error: User not found");
            return;
        }
        user.setUserPassword(newPassword);
        System.out.println("Password updated successfully!");
    }

    // User 自己换 password
    public void userChangePassword(String userId, String newPassword) {
        if (newPassword == null || newPassword.trim().isEmpty()) {
            System.out.println("Error: Password cannot be empty");
            return;
        }

        User user = dataRetriever.findUserById(userId);
        user.setUserPassword(newPassword);
        System.out.println("Password updated successfully!");
    }

    // 删除User
    public boolean deleteUser(String userId) {
        User user = dataRetriever.findUserById(userId);
        if (user == null) {
            System.out.println("Error: User not found");
            return false;
        }

        //还有loan或者Overdue就不能Delete
        for (LoanRecord loan : dataRetriever.getLoanRecords()) {
            if (loan.getUser().getUserId().equals(userId) && loan.getReturnDate() == null) {
                System.out.println("Error: Cannot delete user - they have active loans (On Loan or Overdue)");
                return false;
            }
        }

        return true;
    }

    // 确认删除
    public void confirmDelete(String userId) {
        User user = dataRetriever.findUserById(userId);
        removeUserLoanRecords(userId);
        dataRetriever.getUsers().remove(user);
        System.out.println("User deleted successfully!");
    }

    // 删除Loan记录
    private void removeUserLoanRecords(String userId) {
        ArrayList<LoanRecord> records = dataRetriever.getLoanRecords();
        
        for (int i = records.size() - 1; i >= 0; i--) {
            LoanRecord record = records.get(i);
            if (record.getUser().getUserId().equals(userId)) {
                records.remove(i);  
            }
        }
    }
    
    // List all users
    public void listUsers(int select) {
        ArrayList<User> users = dataRetriever.getUsers();
        int o = 0;
        
        if(select == 1){

        System.out.println("--------------------------------------------------");
        System.out.println("| No | User ID |    User Name    |   User Type   |");
        System.out.println(" ------------------------------------------------ ");

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            System.out.printf("| %02d | %-7s | %-15s | %-13s |\n",
                    ++o,
                    user.getUserId(),
                    user.getUserName(),
                    user.getUserType());
        }

        System.out.println(" ------------------------------------------------ ");

    }else if (select == 2){

        System.out.println("--------------------------------------------------");
        System.out.println("| No | User ID |    User Name    |   User Type   |");
        System.out.println(" ------------------------------------------------ ");

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user instanceof Student) {
            System.out.printf("| %02d | %-7s | %-15s | %-13s |\n",
                    ++o,
                    user.getUserId(),
                    user.getUserName(),
                    user.getUserType());
            }
        }

        System.out.println(" ------------------------------------------------ ");

    }else if (select == 3){

        System.out.println("--------------------------------------------------");
        System.out.println("| No | User ID |    User Name    |   User Type   |");
        System.out.println(" ------------------------------------------------ ");

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user instanceof Teacher) {
            System.out.printf("| %02d | %-7s | %-15s | %-13s |\n",
                    ++o,
                    user.getUserId(),
                    user.getUserName(),
                    user.getUserType());
            }
        }

        System.out.println(" ------------------------------------------------ ");

    }else{
        System.out.println("Invalid Input! Please select a valid number!");
    }

    }
}