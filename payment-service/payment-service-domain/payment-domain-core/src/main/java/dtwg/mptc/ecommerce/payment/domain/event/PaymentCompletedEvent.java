package dtwg.mptc.ecommerce.payment.domain.event;

import dtwg.mptc.ecommerce.payment.domain.entity.Payment;

import java.time.ZonedDateTime;
import java.util.Collections;

public class PaymentCompletedEvent extends PaymentEvent {

    public PaymentCompletedEvent(Payment payment,
                            ZonedDateTime createdAt) {
        super(payment, createdAt, Collections.emptyList());
    }
}
