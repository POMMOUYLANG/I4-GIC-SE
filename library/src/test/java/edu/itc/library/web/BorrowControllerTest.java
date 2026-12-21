package edu.itc.library.web;

import edu.itc.library.loan.CopyNotAvailableException;
import edu.itc.library.loan.LoanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BorrowController.class)
@Import(ApiExceptionHandler.class)
class BorrowControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean LoanService loanService;

    @Test
    void unavailableCopyReturns409ProblemDetail() throws Exception {
        when(loanService.borrow(1L, List.of("C-100")))
                .thenThrow(new CopyNotAvailableException("C-100"));

        mvc.perform(post("/api/loans")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {"memberId":1,"barcodes":["C-100"]}"""))
           .andExpect(status().isConflict())
           .andExpect(content().contentType(MediaType.APPLICATION_PROBLEM_JSON))
           .andExpect(jsonPath("$.status").value(409))
           .andExpect(jsonPath("$.title").value("Copy not available"))
           .andExpect(jsonPath("$.barcode").value("C-100"));
    }
}
