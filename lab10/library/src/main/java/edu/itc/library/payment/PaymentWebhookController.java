package edu.itc.library.payment;

import edu.itc.library.loan.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhooks/payments")
public class PaymentWebhookController {
    private final LoanService loanService;
    private final WebhookSignatureVerifier verifier;

    public PaymentWebhookController(LoanService s, WebhookSignatureVerifier v) {
        this.loanService = s;
        this.verifier = v;
    }

    @PostMapping
    public ResponseEntity<Void> onEvent(@RequestBody PaymentEvent event,
                                        @RequestHeader("X-Signature") String sig) {
        if (!verifier.isValid(event, sig)) return ResponseEntity.status(401).build();
        if (event.status() == PaymentStatus.SUCCEEDED) loanService.onFinePaid(event.ref());
        return ResponseEntity.ok().build();
    }
}
