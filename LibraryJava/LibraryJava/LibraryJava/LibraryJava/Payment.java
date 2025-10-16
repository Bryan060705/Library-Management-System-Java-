import java.util.Date;

public class Payment {
    
    private LoanRecord loanRecord;
    private double amount;
    private Date paymentDate;
    private String userId; 
    private String bookId;

    public Payment(LoanRecord loanRecord) {
        this.loanRecord = loanRecord;
        this.amount = loanRecord.getFineAmount();
        this.paymentDate = new Date(); 
        this.userId = loanRecord.getUser().getUserId();
        this.bookId = loanRecord.getBook().getBookId();
        processPayment();
    }




    private void processPayment() {
        if (amount > 0) {
            loanRecord.resetBorrowDate(); 
            System.out.printf("Payment of RM%.2f processed successfully for loan of book %s. Borrow date has been reset.\n",
                    amount, loanRecord.getBook().getBookId());
            Main.waitTwoSec();
        }
    }




    public LoanRecord getLoanRecord() {
        return loanRecord;
    }

    public double getAmount() {
        return amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public String getUserId() {
        return userId;
    }

    public String getBookId() {
        return bookId;
    }
    
}
