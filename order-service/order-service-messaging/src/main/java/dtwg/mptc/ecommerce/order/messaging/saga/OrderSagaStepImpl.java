package dtwg.mptc.ecommerce.order.messaging.saga;

import dtwg.mptc.ecommerce.business.domain.valueobject.PaymentStatus;
import dtwg.mptc.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import dtwg.mptc.ecommerce.order.domain.dto.CreateOrderCommand;
import dtwg.mptc.ecommerce.order.domain.dto.CreateOrderResult;
import dtwg.mptc.ecommerce.order.domain.usecase.CancelOrderPaymentUseCase;
import dtwg.mptc.ecommerce.order.domain.usecase.CreateOrderUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.BusinessActionContextUtil;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class OrderSagaStepImpl implements OrderSagaStep  {
    private final CreateOrderUseCase createOrderUseCase;
    private final CancelOrderPaymentUseCase cancelOrderPaymentUseCase;

    @Override
    public CreateOrderResult createOrder(BusinessActionContext context, CreateOrderCommand command) {
        CreateOrderResult result = createOrderUseCase.execute(command);
        log.info("Create order result: {}", result);
        BusinessActionContextUtil.addContext("orderId", result.orderId().toString());
        BusinessActionContextUtil.addContext("customerId", command.customerId().toString());
        BusinessActionContextUtil.addContext("price", command.price().toPlainString());
        return result;
    }

    @Override
    public boolean cancelOrder(BusinessActionContext context) {
        Object rawOrderId = context.getActionContext("orderId");
        if (rawOrderId == null) {
            log.warn("Empty compensation for CancelOrder: orderId not present in context");
            return true;
        }
        String orderId = String.valueOf(rawOrderId);
        CancelOrderPaymentCommand cancelCmd = CancelOrderPaymentCommand.builder()
                .orderId(orderId)
                .customerId(String.valueOf(context.getActionContext("customerId")))
                .paymentStatus(PaymentStatus.CANCELLED)
                .createdAt(Instant.now())
                .failureMessages(List.of("Saga rolled back by Seata TC"))
                .build();
        cancelOrderPaymentUseCase.execute(cancelCmd);
        return true;
    }
}
