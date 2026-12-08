package dtwg.mptc.ecommerce.order.domain.port.output.repository;

import dtwg.mptc.ecommerce.business.domain.valueobject.OrderId;
import dtwg.mptc.ecommerce.order.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);

     Optional<Order> findById(OrderId orderId);
}
