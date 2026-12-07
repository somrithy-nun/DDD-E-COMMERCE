package dtwg.mptc.ecommerce.payment.domain.usecase;

import dtwg.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import dtwg.mptc.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {
    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Start completePayment use case with orderId: {}", createPaymentCommand.orderId());
    }

    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Start cancelPayment use case with orderId: {}", cancelPaymentCommand.orderId());
    }
}
