package dtwg.mptc.ecommerce.payment.messaging.publisher;

import dtwg.mptc.ecommerce.payment.domain.event.PaymentFailedEvent;
import dtwg.mptc.ecommerce.payment.domain.port.output.message.PaymentFailedMessagePublisher;
import dtwg.mptc.ecommerce.payment.messaging.mapper.PaymentMessagingMapper;
import dtwg.mptc.ecommerce.rocketmq.model.PaymentResponseModel;
import dtwg.mptc.ecommerce.rocketmq.producer.RocketMQProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageConst;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import org.springframework.messaging.Message;


@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentFailedRocketMQPublisher implements PaymentFailedMessagePublisher {

    private final PaymentMessagingMapper paymentMessagingMapper;
    private final RocketMQProducer rocketMQProducer;

    @Override
    public void publish(PaymentFailedEvent domainEvent) {
        PaymentResponseModel paymentResponseModel = paymentMessagingMapper.toPaymentResponseModel(domainEvent);
        log.info("Publishing payment failed event for order ID: {}", paymentResponseModel);
        Message<PaymentResponseModel> msgPayload = MessageBuilder.withPayload(paymentResponseModel)
                .setHeader(MessageConst.PROPERTY_TAGS, "failed")
                .setHeader(MessageConst.PROPERTY_KEYS, paymentResponseModel.paymentId())
                .build();
        rocketMQProducer.send("ecommerce_payment", "failed", msgPayload);
    }
}

