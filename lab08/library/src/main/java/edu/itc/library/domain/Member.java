package edu.itc.library.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Member {
    @Id
    private UUID id;
    private String name;

    @Embedded
    @AttributeOverride(name = "address", column = @Column(name = "email"))
    private Email email;

    private String phone;

    @Enumerated(EnumType.STRING)
    private ContactPreference preference = ContactPreference.EMAIL;

    @OneToMany(mappedBy = "member")
    private List<Loan> loans = new ArrayList<>();

    @OneToMany
    @JoinColumn(name = "member_id")
    private List<Fine> fines = new ArrayList<>();

    protected Member() {}

    protected Member(UUID id, String name, Email email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public abstract int maxLoans();

    public abstract int loanPeriodDays();

    public List<Loan> activeLoans() {
        return loans.stream().filter(l -> l.returnedOn() == null).toList();
    }

    public List<Fine> openFines() {
        return fines.stream().filter(f -> !f.paid()).toList();
    }

    public boolean canBorrow() {
        return activeLoans().size() < maxLoans() && openFines().isEmpty();
    }

    public BorrowResult borrow(Copy copy, LocalDate today) {
        if (activeLoans().size() >= maxLoans()) {
            return new Rejected("loan limit " + maxLoans() + " reached");
        }
        if (copy.status() != CopyStatus.AVAILABLE) {
            return new Rejected("copy not available");
        }
        if (!openFines().isEmpty()) {
            return new Rejected("unpaid fines");
        }
        Loan loan = new Loan(UUID.randomUUID(), this, copy, today, today.plusDays(loanPeriodDays()));
        copy.markOnLoan();
        loans.add(loan);
        return new Borrowed(loan);
    }

    public void addFine(Fine fine) {
        fines.add(fine);
    }

    public void preferContact(ContactPreference preference) {
        this.preference = preference;
    }

    public UUID id() { return id; }
    public String name() { return name; }
    public Email email() { return email; }
    public String phone() { return phone; }
    public ContactPreference preference() { return preference; }
}
