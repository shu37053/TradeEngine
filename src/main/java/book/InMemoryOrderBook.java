package book;

import model.Trade;
import model.order.Order;

import java.util.*;

public class InMemoryOrderBook implements OrderBook {
    private final String symbol;
    private final TreeMap<Double, Queue<Order>> buyOrder;
    private final TreeMap<Double, Queue<Order>> sellOrder;
    private double lastTradePrice;

    public InMemoryOrderBook(String symbol) {
        this.symbol = symbol;
        buyOrder = new TreeMap<>(Comparator.reverseOrder());
        sellOrder = new TreeMap<>();
        lastTradePrice = 0.0;
    }

    @Override
    public List<Trade> addOrder(final Order order) {
        List<Trade> trades = switch (order.getType()) {
            case BUY -> handleBuyOrder(order);
            case SELL -> handleSellOrder(order);
        };
        return trades;
    }

    private List<Trade> handleBuyOrder(Order buyOrder) {
        List<Trade> executedTrade = new ArrayList<>();
        while (!sellOrder.isEmpty()) {
            Map.Entry<Double, Queue<Order>> sellOrders= sellOrder.firstEntry();
            if(sellOrders.getKey()<=buyOrder.getPrice())
        }
    }

    private List<Trade> handleSellOrder(Order order) {

    }

    @Override
    public double getTradePrice() {
        return 0;
    }
}
