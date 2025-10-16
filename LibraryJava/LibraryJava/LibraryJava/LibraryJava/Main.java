public class Main {

    public static void main(String[] args) {

        DataRetriever dataRetriever = new DataRetriever();
        Verification verification = new Verification(dataRetriever);
        AdminFunction adminFunction = new AdminFunction(dataRetriever);
        UserFunction userFunction = new UserFunction(dataRetriever);
        BookFunction bookFunction = new BookFunction(dataRetriever);
        Library library = new Library(dataRetriever);



        LoginMenu loginMenu = new LoginMenu( verification, adminFunction, userFunction, bookFunction, library, dataRetriever);
        loginMenu.displayLoginMenu();
        
    }


    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void waitTwoSec(){
        try {
            Thread.sleep(2000);  // ???? 毫秒
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void waitOneSec(){
        try {
            Thread.sleep(1000);  // ???? 毫秒
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }



    public static void space(){
        System.out.println();
        System.out.println();
        System.out.println();
    }
    
}
