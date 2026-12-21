package edu.itc.library.loan;

public class MemberNotFoundException extends RuntimeException {
    private final Long memberId;

    public MemberNotFoundException(Long memberId) {
        super("Member " + memberId + " not found");
        this.memberId = memberId;
    }

    public Long memberId() { return memberId; }
}
