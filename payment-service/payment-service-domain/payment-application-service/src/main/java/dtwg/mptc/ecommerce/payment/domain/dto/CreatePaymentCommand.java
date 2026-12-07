package dtwg.mptc.ecommerce.payment.domain.dto;

import dtwg.mptc.ecommerce.business.domain.valueobject.PaymentOrderStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record CreatePaymentCommand(
    UUID paymentId,
    UUID orderId,
    UUID customerId,
    BigDecimal price,
    PaymentOrderStatus paymentOrderStatus
) {
}
