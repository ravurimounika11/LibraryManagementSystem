package library;

import java.time.LocalDate;

public class Borrow {

    private int bookId;
    private int memberId;
    private LocalDate issueDate;

    public Borrow(int bookId, int memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = LocalDate.now();
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void displayLoan() {
        System.out.println("----------------------------");
        System.out.println("Book ID    : " + bookId);
        System.out.println("Member ID  : " + memberId);
        System.out.println("Issue Date : " + issueDate);
        System.out.println("----------------------------");
    }
}