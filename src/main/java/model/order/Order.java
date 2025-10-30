package model.order;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
public class Order {
    private final String orderId;
    private final String stockSymbol;
    private final int quantity;
    private final double price;
    private final OrderType type;
    private final Instant orderTime;
}
