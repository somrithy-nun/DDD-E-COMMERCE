package dtwg.mptc.ecommerce.notification;


import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.KafkaListeners;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {


    @KafkaListener(topics = "order-event-topic", groupId = "${spring.application.name}")
    public void listen(String payload) {
        System.out.println("Test");

    }
}
