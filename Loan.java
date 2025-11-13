import java.time.LocalDate;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null || member == null || loanDate == null || dueDate == null)
            throw new IllegalArgumentException("Champs obligatoires");
        if (dueDate.isBefore(loanDate))
            throw new IllegalArgumentException("Date de retour invalide");
        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.status = LoanStatus.ONGOING;
    }

    public void updateStatus(LoanStatus newStatus) {
        if (!status.canTransitionTo(newStatus))
            throw new IllegalStateException("Transition invalide");
        this.status = newStatus;
    }

   
}

