package dtwg.mptc.ecommerce.payment.domain.usecase;

import dtwg.mptc.ecommerce.payment.domain.dto.CreatePaymentCommand;
import dtwg.mptc.ecommerce.payment.domain.entity.CreditEntry;
import dtwg.mptc.ecommerce.payment.domain.entity.CreditHistory;
import dtwg.mptc.ecommerce.payment.domain.entity.Payment;
import dtwg.mptc.ecommerce.payment.domain.event.PaymentCancelledEvent;
import dtwg.mptc.ecommerce.payment.domain.event.PaymentCompletedEvent;
import dtwg.mptc.ecommerce.payment.domain.event.PaymentEvent;
import dtwg.mptc.ecommerce.payment.domain.event.PaymentFailedEvent;
import dtwg.mptc.ecommerce.payment.domain.exception.PaymentDomainException;
import dtwg.mptc.ecommerce.payment.domain.mapper.PaymentDomainMapper;
import dtwg.mptc.ecommerce.payment.domain.output.CreditEntryRepository;
import dtwg.mptc.ecommerce.payment.domain.output.CreditHistoryRepository;
import dtwg.mptc.ecommerce.payment.domain.output.PaymentRepository;
import dtwg.mptc.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import dtwg.mptc.ecommerce.payment.domain.port.output.message.PaymentCancelledMessagePublisher;
import dtwg.mptc.ecommerce.payment.domain.port.output.message.PaymentCompletedMessagePublisher;
import dtwg.mptc.ecommerce.payment.domain.port.output.message.PaymentFailedMessagePublisher;
import dtwg.mptc.ecommerce.payment.domain.service.PaymentDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {

    private final PaymentDomainService paymentDomainService;
    private final PaymentDomainMapper paymentDomainMapper;
    private final CreditEntryRepository creditEntryRepository;
    private final CreditHistoryRepository creditHistoryRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentCompletedMessagePublisher paymentCompletedMessagePublisher;
    private final PaymentCancelledMessagePublisher paymentCancelledMessagePublisher;
    private final PaymentFailedMessagePublisher paymentFailedMessagePublisher;


    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Start completePayment use case with orderId: {}", createPaymentCommand.orderId());
        Payment payment = paymentDomainMapper.createPaymentCommandToPayment(createPaymentCommand);

        CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit entry not found for customer"));

        List<CreditHistory> creditHistories = creditHistoryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit history not found for customer"));

        creditHistories.forEach(creditHistory -> log.info("Credit {} history: {}",
                creditHistory.getTransactionType(),
                creditHistory.getAmount().getAmount()));

        List<String> failureMessages = new ArrayList<>();
        PaymentEvent paymentEvent = paymentDomainService.validateAndInitiatePayment(payment, creditEntry,
                creditHistories, failureMessages);
        log.info("Payment event: {}", paymentEvent);

        // start saving into database
        paymentRepository.save(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.getLast());
        }

        // start publishing event into message broker
        publish(paymentEvent);

    }

    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Start cancelPayment use case with orderId: {}", cancelPaymentCommand.orderId());
        Payment payment = paymentRepository.findByOrderId(cancelPaymentCommand.orderId())
                .orElseThrow(() -> new PaymentDomainException("Payment not found for orderId: " + cancelPaymentCommand.orderId()));

        CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit entry not found for customer"));

        List<CreditHistory> creditHistories = creditHistoryRepository.findByCustomerId(payment.getCustomerId())
                .orElseThrow(() -> new PaymentDomainException("Credit history not found for customer"));

        List<String> failureMessages = new ArrayList<>();

        PaymentEvent paymentEvent = paymentDomainService.validateAndCancelPayment(payment, creditEntry, creditHistories, failureMessages);

        // start saving into database
        paymentRepository.save(payment);
        if (failureMessages.isEmpty()) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(creditHistories.getLast());
        }

        // start publishing event into message broker
        publish(paymentEvent);
    }

    // The domain service returns a PaymentFailedEvent when validation fails (e.g. not enough credit),
    // so pick the publisher from the actual event type instead of casting.
    private void publish(PaymentEvent paymentEvent) {
        switch (paymentEvent) {
            case PaymentCompletedEvent completed -> paymentCompletedMessagePublisher.publish(completed);
            case PaymentCancelledEvent cancelled -> paymentCancelledMessagePublisher.publish(cancelled);
            case PaymentFailedEvent failed -> paymentFailedMessagePublisher.publish(failed);
            default -> throw new PaymentDomainException(
                    "Unsupported payment event: " + paymentEvent.getClass().getSimpleName());
        }
    }

}
