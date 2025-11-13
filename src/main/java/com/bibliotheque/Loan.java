import java.time.LocalDate;

public final class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null || loanDate == null || dueDate == null) {
            throw new IllegalArgumentException("Loan fields cannot be null");
        }
        if (dueDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("Due date must be after loan date");
        }

        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

    public void updateStatus(LocalDate today) {
        if (status == LoanStatus.ONGOING && today.isAfter(dueDate)) {
            status = LoanStatus.LATE;
        }
    }

    public void returnBook() {
        if (status.canTransitionTo(LoanStatus.RETURNED)) {
            status = LoanStatus.RETURNED;
        } else {
            throw new IllegalStateException("Cannot return book: invalid transition");
        }
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LoanStatus getStatus() { return status; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "Loan{" + book.getTitle() + " to " + member.getFullName() +
               ", loanDate=" + loanDate + ", dueDate=" + dueDate +
               ", status=" + status + "}";
    }
}