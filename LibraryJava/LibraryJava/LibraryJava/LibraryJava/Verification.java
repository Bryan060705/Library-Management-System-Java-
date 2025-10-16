public class Verification {
    private DataRetriever dataRetriever;

    public Verification(DataRetriever dataRetriever) {
        this.dataRetriever = dataRetriever;
    }

        //用来检查是不是Admin
    public boolean authenticateAdmin(String UserId, String Userpassword) {
        for (Admin admin : dataRetriever.getAdmins()) {
            if (admin.getAdminId().equals(UserId) && admin.getAdminPassword().equals(Userpassword)) {
                return true;
            }
        }
        return false;
    }

    public boolean authenticateSuperAdmin(String UserId, String Userpassword) {
        if ("Library001".equals(UserId) && "Abc123".equals(Userpassword)) {
            return true;
        }
        return false;
    }

    //用来检查是不是Library001
    public boolean isSuperAdmin(String adminId) {
        return "Library001".equals(adminId);
    }

    //用来检查是不是User
    public boolean authenticateUser(String UserId, String Userpassword) {
        User user = dataRetriever.findUserById(UserId);
        if (user != null && user.getUserPassword().equals(Userpassword)) {
            return true;
        }
        return false;
    }
}
