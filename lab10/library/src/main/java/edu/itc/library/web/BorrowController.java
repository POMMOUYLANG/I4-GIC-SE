package edu.itc.library.web;

import edu.itc.library.loan.LoanDto;
import edu.itc.library.loan.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class BorrowController {
    private final LoanService loanService;

    public BorrowController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<LoanDto> borrow(@Valid @RequestBody BorrowRequest req) {
        return loanService.borrow(req.memberId(), req.barcodes());
    }
}
