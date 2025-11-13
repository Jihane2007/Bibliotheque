import java.time.LocalDate;
import java.util.*;

public final class Library {
    private final Set<Book> books = new HashSet<>();
    private final Set<Member> members = new HashSet<>();
    private final Set<Loan> loans = new HashSet<>();

    public void addBook(Book book) {
        if (book == null || !books.add(book)) {
            throw new IllegalArgumentException("Book already exists or invalid");
        }
    }

    public void registerMember(Member member) {
        if (member == null || !members.add(member)) {
            throw new IllegalArgumentException("Member already registered or invalid");
        }
    }

    public Loan loanBook(Book book, Member member, LocalDate start, LocalDate due) {
        if (book == null || member == null) {
            throw new IllegalArgumentException("Invalid book or member");
        }
        Loan loan = new Loan(book, member, start, due);
        loans.add(loan);
        return loan;
    }

    public List<Loan> getCurrentLoans() {
        List<Loan> list = new ArrayList<>();
        for (Loan l : loans) {
            if (l.getStatus().isActive()) list.add(l);
        }
        return Collections.unmodifiableList(list);
    }

    public Set<Book> getBooks() {
        return Collections.unmodifiableSet(books);
    }

    public Set<Member> getMembers() {
        return Collections.unmodifiableSet(members);
    }
}