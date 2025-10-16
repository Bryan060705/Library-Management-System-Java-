import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    private DataRetriever dataRetriever;

    public Library(DataRetriever dataRetriever) {
        this.dataRetriever = dataRetriever;
    }




    //
    public void borrowBook(String bookId, String userId, Admin admin) {
        //用来检查有没有那本书
        Book book = dataRetriever.findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book not found");
            return;
        }

        //检查书本数量
        if (book.getQuantity() <= 0) {
            System.out.println("Error: No copies of this book available for borrowing");
            return;
        }

        //用来检查有没有那个学生
        User user = dataRetriever.findUserById(userId);
        if (user == null) {
            System.out.println("Error: User not found");
            return;
        }
        
        //学生不可以借ExamPaper
        if (user.getUserType().equals("Student") && book instanceof ExamPaper) {
            System.out.println("Error: Students cannot borrow exam papers");
            return;
        }

        //用来检查那个学生有没有借过这本书，可是还没Return--Code在下面
        if (hasActiveLoanForBook(userId, bookId)) {
            System.out.println("Error: User already borrowed this book");
            return;
        }

        //用来检查那个学生有没有过期没还的书--Code在下面
        if (hasOverdueBooks(userId)) {
            System.out.println("Error: User has overdue books and cannot borrow more");
            return;
        }

        //一个学生最多可以借3本书--Code在下面
        if (getActiveLoansCount(userId) >= user.getMaxBooksAllowed()) {
            System.out.printf("Error: %s has reached maximum borrowing limit (%d books)\n",
                user.getUserType().equals("student") ? "Student" : "Teacher",
                user.getMaxBooksAllowed());
            return;
        }

        book.setQuantity(book.getQuantity() - 1);

        //检查完毕，加Record
        LoanRecord newLoan = new LoanRecord(book, user, admin);
        dataRetriever.addLoanRecord(newLoan);
        System.out.println("Book borrowed successfully! Due date: " +
                new SimpleDateFormat("yyyy-MM-dd").format(newLoan.getDueDate()));
    }





    //还书，要罚款的话会说
    public void returnBook(String bookId, String userId) {
        LoanRecord loan = dataRetriever.findActiveLoan(bookId, userId);
        if (loan == null) {
            System.out.println("Error: No active loan found for this book and student");
            return;
        }

        if (loan.getFineAmount() > 0) {
            System.out.printf("Fine incurred: RM%.2f (Please make payment)\n", loan.getFineAmount());
            return;
        }

        loan.returnBook();
        System.out.println("Book returned successfully!");

    }





    //检查罚款
    public boolean checkPayment(String bookId, String userId) {
        LoanRecord loan = dataRetriever.findActiveLoan(bookId, userId);
        
        if (loan == null) {
            System.out.println("Error: No completed loan found for payment");
            Main.waitOneSec();
            return false;
        }
        
        if (loan.getFineAmount() <= 0) {
            System.out.println("No fines to pay for this loan");
            Main.waitOneSec();
            return false;
        }
    
        System.out.printf("Fine incurred: RM%.2f (Please make payment)\n", loan.getFineAmount());
        return true;
    }









    //给罚款
    public void makePayment(String bookId, String userId, int Cash) {
        LoanRecord loan = dataRetriever.findActiveLoan(bookId, userId);

        if(loan.getFineAmount() < Cash){
            double payback = Cash - loan.getFineAmount();
            System.out.println("Overpaid, Please refund RM " + payback);
        }
        
        if (loan.getFineAmount() > Cash) {
            System.out.println("Error: Insufficient payment amount");
            Main.waitTwoSec();
            return;
        }

        Payment payment = new Payment(loan);  
        dataRetriever.addPayment(payment);
    }







    //学生Check Profile
    public void StudentProfile(String userId){
        User user = dataRetriever.findUserById(userId);
        if (user == null) {
            System.out.println("Error: User not found");
            return;
        }

        ArrayList<LoanRecord> loans = dataRetriever.getLoanRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.println(
                "------------------------------------------------------------------------------");
        System.out.println(
                "| No | Book ID |  Borrow Date  |  Due Date  | Returned |  Status  |   Fine   |");
        System.out.println(
                " ---------------------------------------------------------------------------- ");

                boolean hasRecords = false; 
                
                for (int i = 0; i < loans.size(); i++) {
                    LoanRecord loan = loans.get(i);

                    if (loan.getUser().getUserId().equals(user.getUserId())){
                        hasRecords = true; 

                    String greenColor = "\u001B[32m";
                    String redColor = "\u001B[31m";
                    String resetColor = "\u001B[0m";
                    String yellowColor = "\u001B[33m";
        
                    String status;
                    if (loan.getReturnDate() != null) {
                        status = greenColor + "Returned " + resetColor;
                    } else if (loan.isOverdue()) {
                        status = redColor + "Overdue  " + resetColor;
                    } else {
                        status = yellowColor + "On Loan  " + resetColor;
                    }
        
                    String returnedDate = loan.getReturnDate() != null ? sdf.format(loan.getReturnDate()) : "N/A";
        
                    System.out.printf("| %02d | %-7s | %-13s | %-10s | %-8s | %-9s | %-7s |\n",
                            (i + 1),
                            loan.getBook().getBookId(),
                            sdf.format(loan.getBorrowDate()),
                            sdf.format(loan.getDueDate()),
                            returnedDate,
                            status,
                            loan.getFineAmount() <= 0 ? "---" : String.format("RM%.2f", loan.getFineAmount()));

                }
                }//for loop


                if (!hasRecords) {
                    System.out.printf("| %02d | %-7s | %-13s | %-10s | %-8s | %-9s | %-7s |\n",
                            1,
                            "---",
                            "---",
                            "---",
                            "---",
                            "---",
                            "---");
                }

                System.out.println(
                "------------------------------------------------------------------------------");



    }





    //显示全部Loan
    public void listLoans() {
        ArrayList<LoanRecord> loans = dataRetriever.getLoanRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
        System.out.println(
                "| No | Book ID |  User ID  |  Borrow Date  |  Due Date  |  Returned  |  Status   |   Fine   |  Admin ID  |");
        System.out.println(
                " -------------------------------------------------------------------------------------------------------- ");

        for (int i = 0; i < loans.size(); i++) {
            LoanRecord loan = loans.get(i);

            String greenColor = "\u001B[32m";
                    String redColor = "\u001B[31m";
                    String resetColor = "\u001B[0m";
                    String yellowColor = "\u001B[33m";
        
                    String status;
                    if (loan.getReturnDate() != null) {
                        status = greenColor + "Returned " + resetColor;
                    } else if (loan.isOverdue()) {
                        status = redColor + "Overdue  " + resetColor;
                    } else {
                        status = yellowColor + "On Loan  " + resetColor;
                    }

            double fine = loan.getFineAmount();
            String fineStr = fine > 0 ? String.format("RM%.2f", fine) : "---";

            String returnedDate = loan.getReturnDate() != null ? sdf.format(loan.getReturnDate()) : "N/A";

            System.out.printf("| %02d | %-7s | %-9s | %-13s | %-10s | %-10s | %-9s | %-8s | %-10s |\n",
                    (i + 1),
                    loan.getBook().getBookId(),
                    loan.getUser().getUserId(),
                    sdf.format(loan.getBorrowDate()),
                    sdf.format(loan.getDueDate()),
                    returnedDate,
                    status,
                    fineStr,
                    loan.getAdmin().getAdminId());
        }

        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
    }





    //检查ID
    public void checkStudentId(String id){
        User user = dataRetriever.findUserById(id);
        if (user == null) {
            System.out.println("Error: User ID not found");
            return;
        }

        ArrayList<LoanRecord> loans = dataRetriever.getLoanRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
        System.out.println(
                "| No | Book ID |  User ID  |  Borrow Date  |  Due Date  |  Returned  |  Status   |   Fine   |  Admin ID  |");
        System.out.println(
                " -------------------------------------------------------------------------------------------------------- ");

                boolean hasRecords = false; 

                for (int i = 0; i < loans.size(); i++) {
                    LoanRecord loan = loans.get(i);

                    if (loan.getUser().getUserId().equals(user.getUserId())){
                        hasRecords = true; 

                        String greenColor = "\u001B[32m";
                        String redColor = "\u001B[31m";
                        String resetColor = "\u001B[0m";
                        String yellowColor = "\u001B[33m";
            
                        String status;
                        if (loan.getReturnDate() != null) {
                            status = greenColor + "Returned " + resetColor;
                        } else if (loan.isOverdue()) {
                            status = redColor + "Overdue  " + resetColor;
                        } else {
                            status = yellowColor + "On Loan  " + resetColor;
                        }
    
                double fine = loan.getFineAmount();
                String fineStr = fine > 0 ? String.format("RM%.2f", fine) : "---";
    
                String returnedDate = loan.getReturnDate() != null ? sdf.format(loan.getReturnDate()) : "N/A";
    
                System.out.printf("| %02d | %-7s | %-9s | %-13s | %-10s | %-10s | %-9s | %-8s | %-10s |\n",
                        (i + 1),
                        loan.getBook().getBookId(),
                        loan.getUser().getUserId(),
                        sdf.format(loan.getBorrowDate()),
                        sdf.format(loan.getDueDate()),
                        returnedDate,
                        status,
                        fineStr,
                        loan.getAdmin().getAdminId());

                }
            }//for loop

            if (!hasRecords) {
                System.out.printf("| %02d | %-7s | %-10s | %-13s | %-10s | %-10s | %-9s | %-8s | %-10s |\n",
                        1,
                        user.getUserId(),
                        "---",
                        "---",
                        "---",
                        "---",
                        "---",
                        "---",
                        "---");
            }

            System.out.println(
                "----------------------------------------------------------------------------------------------------------");
            
    }



    public void checkBookId(String id) {
        Book book = dataRetriever.findBookById(id);
        if (book == null) {
            System.out.println("Error: Book ID not found");
            return;
        }
    
        ArrayList<LoanRecord> loans = dataRetriever.getLoanRecords();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    
        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
        System.out.println(
                "| No | Book ID |  User ID  |  Borrow Date  |  Due Date  |  Returned  |  Status   |   Fine   |  Admin ID  |");
        System.out.println(
                " -------------------------------------------------------------------------------------------------------- ");
    
        boolean hasRecords = false; 
    
        for (int i = 0; i < loans.size(); i++) {
            LoanRecord loan = loans.get(i);
    
            if (loan.getBook().getBookId().equals(book.getBookId())) {
                hasRecords = true; 
    
                String greenColor = "\u001B[32m";
                String redColor = "\u001B[31m";
                String resetColor = "\u001B[0m";
                String yellowColor = "\u001B[33m";
    
                String status;
                if (loan.getReturnDate() != null) {
                    status = greenColor + "Returned " + resetColor;
                } else if (loan.isOverdue()) {
                    status = redColor + "Overdue  " + resetColor;
                } else {
                    status = yellowColor + "On Loan  " + resetColor;
                }
    
                double fine = loan.getFineAmount();
                String fineStr = fine > 0 ? String.format("RM%.2f", fine) : "---";
    
                String returnedDate = loan.getReturnDate() != null ? sdf.format(loan.getReturnDate()) : "N/A";
    
                System.out.printf("| %02d | %-7s | %-9s | %-13s | %-10s | %-10s | %-9s | %-8s | %-10s |\n",
                        (i + 1),
                        loan.getBook().getBookId(),
                        loan.getUser().getUserId(),
                        sdf.format(loan.getBorrowDate()),
                        sdf.format(loan.getDueDate()),
                        returnedDate,
                        status,
                        fineStr,
                        loan.getAdmin().getAdminId());
            }
        }
    
        if (!hasRecords) {
            System.out.printf("| %02d | %-7s | %-9s | %-13s | %-10s | %-10s | %-9s | %-8s | %-10s |\n",
                    1,
                    book.getBookId(),
                    "---",
                    "---",
                    "---",
                    "---",
                    "---",
                    "---",
                    "---");
        }
    
        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
    }






    //显示谁交了罚款
    public void listPayments() {
        ArrayList<Payment> payments = dataRetriever.getPayments();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.println("------------------------------------------------------");
        System.out.println("| No | Book ID |  User ID  |  Amount  | Payment Date |");
        System.out.println(" ----------------------------------------------------");

        for (int i = 0; i < payments.size(); i++) {
            Payment payment = payments.get(i);
            System.out.printf("| %02d | %-7s | %-9s | RM%-6.2f | %-12s |\n",
                    (i + 1),
                    payment.getBookId(),
                    payment.getUserId(),
                    payment.getAmount(),
                    sdf.format(payment.getPaymentDate()));
        }

        System.out.println("------------------------------------------------------");
        System.out.printf("Total fines collected: RM%.2f\n", dataRetriever.getTotalFinesCollected());
    }





    //用来检查那个学生有没有借过这本书，可是还没Return
    private boolean hasActiveLoanForBook(String userId, String bookId) {
        for (LoanRecord loan : dataRetriever.getLoanRecords()) {
            if (loan.getUser().getUserId().equals(userId) &&
                    loan.getBook().getBookId().equals(bookId) &&
                    loan.getReturnDate() == null) {
                return true;
            }
        }
        return false;
    }





    //用来检查那个学生有没有过期没还的书
    private boolean hasOverdueBooks(String userId) {
        for (LoanRecord loan : dataRetriever.getLoanRecords()) {
            if (loan.getUser().getUserId().equals(userId) &&
                    loan.isOverdue()) {
                return true;
            }
        }
        return false;
    }




    //一个学生最多可以借3本书
    private int getActiveLoansCount(String userId) {
        int count = 0;
        for (LoanRecord loan : dataRetriever.getLoanRecords()) {
            if (loan.getUser().getUserId().equals(userId) &&
                    loan.getReturnDate() == null) {
                count++;
            }
        }
        return count;
    }


    //检查名字
    public void checkBookByName(String Book, Scanner input1) {
        String bookName = Book.toLowerCase();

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
        System.out.println("-----------------------------------------------------------------------------------------------------");
        System.out.println("| No | Book ID |  Book Name  |      Category      |   Subject/Genre   |     Type/Author     | Stock |");
        System.out.println(" --------------------------------------------------------------------------------------------------- ");

        for (Book book : dataRetriever.getBooks()) {
            if (book.getBookName().toLowerCase().contains(bookName)) {
                ++i;
                if (book instanceof ExamPaper) {
                    ExamPaper examPaper = (ExamPaper) book;
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            examPaper.getSubject(),
                            examPaper.getType(),
                            book.getQuantity());
                } else if (book instanceof Novel) {
                    Novel novel = (Novel) book;
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            novel.getLiteraryGenres(),
                            novel.getAuthor(),
                            book.getQuantity());
                } else if (book instanceof StudyMaterial) {
                    StudyMaterial material = (StudyMaterial) book;
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            material.getSubjectArea(),
                            material.getMaterial(),
                            book.getQuantity());
                } else {
                    // 普通书籍
                    System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-18s | %-5d |\n",
                            i,
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            "N/A",
                            "N/A",
                            book.getQuantity());
                }
                found = true;
            }
        }

        if (found) {
            System.out.println(" --------------------------------------------------------------------------------------------------- ");
        }

        if (!found) {
            System.out.printf("| %-2d | %-7s | %-11s | %-18s | %-17s | %-19s | %-5d |\n", i,"---", "---", "---", "---", "---", 0);
            System.out.println(" --------------------------------------------------------------------------------------------------- ");
        }

        System.out.println("Press Any Key to Back~");
        input1.nextLine();
    }

    





    
}

