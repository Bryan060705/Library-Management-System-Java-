import java.util.ArrayList;

public class AdminFunction {

    private DataRetriever dataRetriever;

    public AdminFunction(DataRetriever dataRetriever) {
        this.dataRetriever = dataRetriever;
    }



    //加新的Admin
    public void addAdmin(String adminId, String adminPassword) {
        if (adminId == null || adminId.trim().isEmpty()) {
            System.out.println("Error: Admin ID cannot be empty");
            return;
        }
        
        if (adminPassword == null || adminPassword.trim().isEmpty()) {
            System.out.println("Error: Admin password cannot be empty");
            return;
        }

        if (dataRetriever.findAdminById(adminId) != null) {
            System.out.println("Error: Admin ID already exists");
            return;
        }
        dataRetriever.getAdmins().add(new Admin(adminId, adminPassword));
        System.out.println("Admin added successfully!");
    }




    //换AdminID
    public void changeAdminId(String oldId, String newId) {
        if ("Library001".equals(oldId)) {
            System.out.println("Error: Cannot change super admin ID");
            return;
        }

        if (newId == null || newId.trim().isEmpty()) {
            System.out.println("Error: Admin ID cannot be empty");
            return;
        }

        Admin admin = dataRetriever.findAdminById(oldId);
        if (admin == null) {
            System.out.println("Error: Admin not found");
            return;
        }
        if (dataRetriever.findAdminById(newId) != null) {
            System.out.println("Error: New ID already exists");
            return;
        }
        admin.setAdminId(newId);
        System.out.println("Admin ID changed successfully!");
    }




    //换Admin的密码
    public void changeAdminPassword(String adminId, String newPassword) {
        if (newPassword == null || newPassword.trim().isEmpty()) {
            System.out.println("Error: Admin password cannot be empty");
            return;
        }

        Admin admin = dataRetriever.findAdminById(adminId);
        if (admin == null) {
            System.out.println("Error: Admin not found");
            return;
        }
        admin.setAdminPassword(newPassword);
        System.out.println("Password updated successfully!");
    }




    //删除Admin
    public boolean deleteAdmin(String adminId) {
        if ("Library001".equals(adminId)) {
            System.out.println("Error: Cannot delete super admin");
            return false;
        }

        Admin admin = dataRetriever.findAdminById(adminId); //缩短那个Code
        if (admin == null) {
            System.out.println("Error: Admin not found");
            return false;
        }
        return true;
    }


    public void confirmDelete(String adminId){
        Admin admin = dataRetriever.findAdminById(adminId); //缩短那个Code
        dataRetriever.getAdmins().remove(admin);
        System.out.println("Admin deleted successfully!");
    }




    
    //显示所有Admin
    public void listAdmins() {
        ArrayList<Admin> admins = dataRetriever.getAdmins();
        System.out.println("----------------------------------");
        System.out.println("| No | Admin ID | Admin Password |");
        System.out.println(" -------------------------------- ");

        for (int i = 1; i < admins.size(); i++) {
            Admin admin = admins.get(i);
            System.out.printf("| %02d | %-8s | %-14s |\n",
                    (i),
                    admin.getAdminId(),
                    admin.getAdminPassword());
        }

        System.out.println("----------------------------------");
    }



}
