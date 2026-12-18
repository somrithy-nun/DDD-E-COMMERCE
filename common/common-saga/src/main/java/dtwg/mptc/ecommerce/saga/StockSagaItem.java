package dtwg.mptc.ecommerce.saga;


import java.util.UUID;

public record StockSagaItem(
        UUID productId,
        Integer quantity
) {}

