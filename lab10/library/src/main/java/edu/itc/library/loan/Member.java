package edu.itc.library.loan;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Member {
    @Id @GeneratedValue private Long id;
    private String email;
    private int maxLoans;

    protected Member() { }

    public Member(Long id, String email, int maxLoans) {
        this.id = id;
        this.email = email;
        this.maxLoans = maxLoans;
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public int maxLoans() { return maxLoans; }
}
