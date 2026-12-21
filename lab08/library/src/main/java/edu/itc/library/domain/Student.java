package edu.itc.library.domain;

import jakarta.persistence.Entity;
import java.util.UUID;

@Entity
public class Student extends Member {
    private String studentNo;
    private String programme;

    protected Student() {}

    public Student(UUID id, String name, Email email, String studentNo) {
        super(id, name, email);
        this.studentNo = studentNo;
    }

    @Override
    public int maxLoans() {
        return 5;
    }

    @Override
    public int loanPeriodDays() {
        return 14;
    }

    public String studentNo() { return studentNo; }
    public String programme() { return programme; }
}
