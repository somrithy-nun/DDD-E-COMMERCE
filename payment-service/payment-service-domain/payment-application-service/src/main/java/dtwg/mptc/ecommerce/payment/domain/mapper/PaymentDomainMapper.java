package dtwg.mptc.ecommerce.payment.domain.mapper;

import dtwg.mptc.ecommerce.business.domain.valueobject.PaymentId;
import dtwg.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import dtwg.mptc.ecommerce.payment.domain.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface PaymentDomainMapper {
  @Mapping(source = "orderId", target = "orderId.value")
  @Mapping(source = "customerId", target = "customerId.value")
  @Mapping(source = "price", target = "price.amount")
  // Payment.Builder names this property "id" (not "paymentId")
  @Mapping(source = "paymentId", target = "id")
  @Mapping(target = "paymentStatus", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  Payment createPaymentCommandToPayment(CreatePaymentCommand createPaymentCommand);

  // Keep the id null when the command has no paymentId, so Payment.initializePayment() can generate it
  default PaymentId toPaymentId(UUID paymentId) {
    return paymentId == null ? null : new PaymentId(paymentId);
  }
}
