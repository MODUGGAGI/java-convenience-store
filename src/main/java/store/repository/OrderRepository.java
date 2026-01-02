package store.repository;

import java.util.ArrayList;
import java.util.List;
import store.domain.Order;

public class OrderRepository {

    private final List<Order> orders = new ArrayList<>();

    public List<Order> addOrder(List<Order> customerOrder) {
        customerOrder.stream().map(orders::add);
        return orders;
    }

    public void finishOrder(Order order) {
        orders.remove(order);
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders);
    }
}
