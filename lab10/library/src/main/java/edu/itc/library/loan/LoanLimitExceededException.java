package edu.itc.library.loan;

public class LoanLimitExceededException extends RuntimeException {
    private final Long memberId;
    private final int maxLoans;

    public LoanLimitExceededException(Long memberId, int maxLoans) {
        super("Member " + memberId + " reached " + maxLoans + " loans");
        this.memberId = memberId;
        this.maxLoans = maxLoans;
    }

    public Long memberId() { return memberId; }
    public int maxLoans() { return maxLoans; }
}
