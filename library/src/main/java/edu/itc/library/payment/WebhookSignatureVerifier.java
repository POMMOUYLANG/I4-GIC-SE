package edu.itc.library.payment;

import org.springframework.stereotype.Component;

@Component
public class WebhookSignatureVerifier {
    public boolean isValid(PaymentEvent event, String sig) {
        return sig != null && !sig.isBlank();
    }
}
