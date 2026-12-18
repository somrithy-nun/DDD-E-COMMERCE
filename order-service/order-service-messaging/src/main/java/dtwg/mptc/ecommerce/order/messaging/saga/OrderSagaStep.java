package dtwg.mptc.ecommerce.order.messaging.saga;

import dtwg.mptc.ecommerce.order.domain.dto.CreateOrderCommand;
import dtwg.mptc.ecommerce.order.domain.dto.CreateOrderResult;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.BusinessActionContextParameter;
import org.apache.seata.saga.rm.api.CompensationBusinessAction;
import org.apache.seata.saga.rm.api.SagaTransactional;

@SagaTransactional
public interface OrderSagaStep {
    @CompensationBusinessAction(name = "createOrderStep", compensationMethod = "cancelOrder")
    CreateOrderResult createOrder(
            BusinessActionContext context,
            @BusinessActionContextParameter(paramName = "command") CreateOrderCommand command
    );

    boolean cancelOrder(BusinessActionContext context);
}
