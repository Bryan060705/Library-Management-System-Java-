import java.util.ArrayList;

public class BookFunction {

    private DataRetriever dataRetriever;

    public BookFunction(DataRetriever dataRetriever) {
        this.dataRetriever = dataRetriever;
    }

    // 验证书本信息
    public boolean validateBook(String bookId, String bookName, int quantity) {
        if (bookId == null || bookId.trim().isEmpty()) {
            System.out.println("Error: Book ID cannot be empty");
            return false;
        }

        if (bookName == null || bookName.trim().isEmpty()) {
            System.out.println("Error: Book Name cannot be empty");
            return false;
        }

        if (quantity <= 0) {
            System.out.println("Error: Quantity must be positive");
            return false;
        }

        if (dataRetriever.findBookById(bookId) != null) {
            System.out.println("Error: Book ID already exists");
            return false;
        }

        return true;
    }

    // 添加书籍
    public void addBook(Book newBook) {
        dataRetriever.getBooks().add(newBook);
        System.out.println("Book added successfully!");
    }

    // 换书的ID
    public void changeBookId(String oldId, String newId) {
        if (newId == null || newId.trim().isEmpty()) {
            System.out.println("Error: Book ID cannot be empty");
            return;
        }

        Book book = dataRetriever.findBookById(oldId);
        if (book == null) {
            System.out.println("Error: Book not found");
            return;
        }
        if (dataRetriever.findBookById(newId) != null) {
            System.out.println("Error: New ID already exists");
            return;
        }
        book.setBookId(newId);
        System.out.println("Book ID changed successfully!");
    }

    // 换书的名字
    public void changeBookName(String bookId, String bookName) {
        if (bookName == null || bookName.trim().isEmpty()) {
            System.out.println("Error: Book Name cannot be empty");
            return;
        }

        Book book = dataRetriever.findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book not found");
            return;
        }
        book.setBookName(bookName);
        System.out.println("Book name updated successfully!");
    }

    // 删除书本
    public boolean deleteBook(String bookId) {
        Book book = dataRetriever.findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book not found");
            return false;
        }

        //还有loan或者Overdue就不能Delete
        for (LoanRecord loan : dataRetriever.getLoanRecords()) {
            if (loan.getBook().getBookId().equals(bookId) && loan.getReturnDate() == null) {
                System.out.println("Error: Cannot delete book - it has active loans (On Loan or Overdue)");
                return false;
            }
        }

        return true;
    }

    // 确认删除
    public void confirmDelete(String bookId) {
        Book book = dataRetriever.findBookById(bookId);
        removeStudentLoanRecords(bookId);
        dataRetriever.getBooks().remove(book);
        System.out.println("Book deleted successfully!");
    }

    // 删除所属的loan
    private void removeStudentLoanRecords(String bookId) {
        ArrayList<LoanRecord> records = dataRetriever.getLoanRecords();

        // 从后往前跑，避免影响
        for (int i = records.size() - 1; i >= 0; i--) {
            LoanRecord record = records.get(i);
            if (record.getBook().getBookId().equals(bookId)) {
                records.remove(i);
            }
        }
    }

    // 显示全部书本
    public void listBooks(int select) {
        ArrayList<Book> books = dataRetriever.getBooks();
        int no = 0;

        if (select == 1) {
            System.out.println("-----------------------------------------------------------");
            System.out.println("| No | Book ID |  Book Name  |      Category      | Stock |");
            System.out.println(" --------------------------------------------------------- ");

            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                System.out.printf("| %02d | %-7s | %-11s | %-18s | %-5d |\n",
                        (no += 1),
                        book.getBookId(),
                        book.getBookName(),
                        book.getCategory(),
                        book.getQuantity());
            }
            System.out.println(" --------------------------------------------------------- ");

        } else if (select == 2) {
            System.out.println(
                    "-------------------------------------------------------------------------------------------------");
            System.out.println(
                    "| No | Book ID |  Book Name  |      Category      |   Literary Genres  |     Author     | Stock |");
            System.out.println(
                    " ----------------------------------------------------------------------------------------------- ");

            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                if (book instanceof Novel) {
                    System.out.printf("| %02d | %-7s | %-11s | %-18s | %-18s | %-14s | %-5d |\n",
                            (no += 1),
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            book.getLiteraryGenres(),
                            book.getAuthor(),
                            book.getQuantity());
                }
            }
            System.out.println(
                    " ----------------------------------------------------------------------------------------------- ");

        } else if (select == 3) {
            System.out.println(
                    "-------------------------------------------------------------------------------------------------");
            System.out.println(
                    "| No | Book ID |  Book Name  |      Category      |   Subject Area   |     Material     | Stock |");
            System.out.println(
                    " ----------------------------------------------------------------------------------------------- ");

            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                if (book instanceof StudyMaterial) {
                    System.out.printf("| %02d | %-7s | %-11s | %-18s | %-16s | %-16s | %-5d |\n",
                            (no += 1),
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            book.getSubjectArea(),
                            book.getMaterial(),
                            book.getQuantity());
                }
            }
            System.out.println(
                    " ----------------------------------------------------------------------------------------------- ");

        } else if (select == 4) {
            System.out
                    .println("-----------------------------------------------------------------------------------------------");
            System.out
                    .println("| No | Book ID |  Book Name  |      Category      |      Subject      |     Grade     | Stock |");
            System.out
                    .println(" --------------------------------------------------------------------------------------------- ");

            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                if (book instanceof ExamPaper) {
                    System.out.printf("| %02d | %-7s | %-11s | %-18s | %-17s | %-13s | %-5d |\n",
                            (no += 1),
                            book.getBookId(),
                            book.getBookName(),
                            book.getCategory(),
                            book.getSubject(),
                            book.getType(),
                            book.getQuantity());
                }
            }
            System.out
                    .println(" --------------------------------------------------------------------------------------------- ");
        }else{
            System.out.println("Invalid Input! Please select a valid number!");
        }

    }


    

}
