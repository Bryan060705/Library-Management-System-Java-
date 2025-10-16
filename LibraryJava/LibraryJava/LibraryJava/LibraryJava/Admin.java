public class Admin {

    
    private String adminId;
    private String adminPassword;
    
    public Admin(String adminId){
        this.adminId = adminId;
    }

    public Admin(String adminId, String adminPassword){
        this.adminId = adminId;
        this.adminPassword = adminPassword;
    }

    public String getAdminId() {
        return adminId;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public void setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
    }




}