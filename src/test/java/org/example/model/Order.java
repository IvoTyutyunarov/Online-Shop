package org.example.model;

import java.util.List;

public class Order {
    private int id;
    private String customerEmail;
    private String shippingAddress;
    private String paymentMethod;
    private String status; // "pending" | "processing" | "shipped" | "delivered"
    private List<OrderItem> items;
    private double totalAmount;

    public Order(int id, String customerEmail, String shippingAddress,
                 String paymentMethod, List<OrderItem> items) {
        this.id              = id;
        this.customerEmail   = customerEmail;
        this.shippingAddress = shippingAddress;
        this.paymentMethod   = paymentMethod;
        this.items           = items;
        this.status          = "pending";
        this.totalAmount     = items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    public int    getId()              { return id; }
    public String getCustomerEmail()   { return customerEmail; }
    public String getShippingAddress() { return shippingAddress; }
    public String getPaymentMethod()   { return paymentMethod; }
    public String getStatus()          { return status; }
    public void   setStatus(String s)  { this.status = s; }
    public List<OrderItem> getItems()  { return items; }
    public double getTotalAmount()     { return totalAmount; }
}
