package transaction;

import book.Book;
import member.Member;
import java.time.LocalDate;

public class Transaction {

    private String transactionId;
    private Member member;
    private Book book;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private boolean returned;

    public Transaction(String transactionId, Member member, Book book, LocalDate issueDate) {
        this.transactionId = transactionId;
        this.member = member;
        this.book = book;
        this.issueDate = issueDate;
        this.returned = false;
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned() { return returned; }

    // Mark book as returned
    public void returnBook(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.returned = true;
    }

    @Override
    public String toString() {
        return "Transaction [ID=" + transactionId + ", Member=" + member.getName() +
               ", Book=" + book.getTitle() + ", Issued=" + issueDate + 
               ", Returned=" + (returned ? returnDate : "Not yet") + "]";
    }
}
