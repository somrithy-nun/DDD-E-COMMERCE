package dtwg.mptc.ecommerce.order.domain.port.input;

import dtwg.mptc.ecommerce.order.domain.dto.CreateOrderCommand;
import dtwg.mptc.ecommerce.order.domain.dto.CreateOrderResult;

public interface CreateOrderInputPort {
    CreateOrderResult execute(CreateOrderCommand createOrderCommand);
}
