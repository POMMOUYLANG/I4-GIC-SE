package edu.itc.library.infrastructure;

import edu.itc.library.domain.Money;
import edu.itc.library.domain.PaymentGateway;
import edu.itc.library.domain.Receipt;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class StripePaymentGateway implements PaymentGateway {
    @Override
    public Receipt charge(Money amount, String token) {
        return new Receipt("stripe_" + UUID.randomUUID(), amount);
    }
}
