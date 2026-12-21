package edu.itc.library.web;

import edu.itc.library.loan.CopyNotAvailableException;
import edu.itc.library.loan.LoanLimitExceededException;
import edu.itc.library.loan.MemberNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(MemberNotFoundException.class)
    ProblemDetail memberNotFound(MemberNotFoundException ex) {
        var pd = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                "Member " + ex.memberId() + " not found");
        pd.setTitle("Member not found");
        pd.setProperty("memberId", ex.memberId());
        return pd;
    }

    @ExceptionHandler(CopyNotAvailableException.class)
    ProblemDetail copyNotAvailable(CopyNotAvailableException ex) {
        var pd = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Copy " + ex.barcode() + " is not available");
        pd.setTitle("Copy not available");
        pd.setProperty("barcode", ex.barcode());
        return pd;
    }

    @ExceptionHandler(LoanLimitExceededException.class)
    ProblemDetail loanLimit(LoanLimitExceededException ex) {
        var pd = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Member " + ex.memberId() + " reached " + ex.maxLoans() + " loans");
        pd.setTitle("Loan limit reached");
        pd.setProperty("memberId", ex.memberId());
        pd.setProperty("maxLoans", ex.maxLoans());
        return pd;
    }
}
