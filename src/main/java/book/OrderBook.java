package book;

import model.Trade;
import model.order.Order;

import java.util.List;

public interface OrderBook {
    List<Trade> addOrder(Order order);
    double getTradePrice();
}
