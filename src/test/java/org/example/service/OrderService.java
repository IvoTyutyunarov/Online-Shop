package org.example.service;

import org.example.model.Order;
import org.example.model.OrderItem;

import java.util.*;
import java.util.stream.Collectors;

public class OrderService {

    private final Map<Integer, Order> orders = new HashMap<>();
    private int nextId = 1;

    private static final List<String> VALID_STATUSES =
            List.of("pending", "processing", "shipped", "delivered");

    public Order placeOrder(String customerEmail, String shippingAddress,
                            String paymentMethod, List<OrderItem> items) {
        if (customerEmail == null || customerEmail.isBlank())   return null;
        if (shippingAddress == null || shippingAddress.isBlank()) return null;
        if (paymentMethod == null || paymentMethod.isBlank())   return null;
        if (items == null || items.isEmpty())                   return null;

        Order order = new Order(nextId++, customerEmail, shippingAddress, paymentMethod, items);
        orders.put(order.getId(), order);
        return order;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public List<Order> getOrdersByStatus(String status) {
        return orders.values().stream()
                .filter(o -> o.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public boolean updateStatus(int orderId, String newStatus, String requesterRole) {
        if (!"admin".equals(requesterRole))           return false;
        if (!VALID_STATUSES.contains(newStatus))      return false;
        Order order = orders.get(orderId);
        if (order == null)                            return false;
        order.setStatus(newStatus);
        return true;
    }

    public Order getOrderById(int id) {
        return orders.get(id);
    }

    public void reset() {
        orders.clear();
        nextId = 1;
    }
}
