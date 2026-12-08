package dtwg.mptc.ecommerce.payment.domain.port.output.message;

import dtwg.mptc.ecommerce.business.domain.event.publisher.DomainEventPublisher;
import dtwg.mptc.ecommerce.payment.domain.event.PaymentFailedEvent;

public interface PaymentFailedMessagePublisher extends DomainEventPublisher<PaymentFailedEvent> {
}