package com.example.Order.service;

import com.example.Order.model.Customer;
import com.example.Order.model.Order;
import com.example.Order.model.OrderItem;
import com.example.Order.model.Product;
import com.example.Order.repository.CustomerRepository;
import com.example.Order.repository.OrderRepository;
import com.example.Order.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    private TwilioService twilioService;

    public Order createOrder(int customerId, List<OrderItem> orderItems) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setPaid(false);

        // Merge duplicate items
        Map<Integer, OrderItem> mergedItems = new HashMap<>();
        for (OrderItem item : orderItems) {
            int pid = item.getProduct().getProductId();
            mergedItems.merge(pid, item, (existing, incoming) -> {
                existing.setQuantity(existing.getQuantity() + incoming.getQuantity());
                return existing;
            });
        }

        double total = 0;     // Base price total
        double totalGst = 0;  // GST total

        for (OrderItem item : mergedItems.values()) {
            Product product = productRepository.findById(item.getProduct().getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            item.setOrder(order);
            item.setProduct(product);

            // Base price (without GST)
            double basePrice = product.getPrice() * item.getQuantity();

            // GST per product (gstRate is stored in Product table, e.g. 5, 12, 18)
            double gst = (basePrice * product.getGst()) / 100.0;

            // Set values in OrderItem
            item.setPrice(basePrice);
            item.setGstAmount(gst);

            total += basePrice;
            totalGst += gst;
        }

        double finalAmount = total + totalGst;

        order.setItems(List.copyOf(mergedItems.values()));
        order.setTotalAmount(total);
        order.setGstAmount(totalGst);
        order.setFinalAmount(finalAmount);

        return orderRepository.save(order);
    }

    @Transactional
    public Order markOrderAsPaid(int orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.isPaid()) {
            throw new RuntimeException("Order is already paid");
        }

        for (OrderItem item : order.getItems()) {
            Product product = productRepository.findById(item.getProduct().getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStockQty() < item.getQuantity()) {
                throw new RuntimeException("Not enough stock for product: " + product.getName());
            }

            product.setStockQty(product.getStockQty() - item.getQuantity());
            productRepository.save(product);
        }

        order.setPaid(true);

        String message = "Dear " + order.getCustomer().getName()
                + ", your payment for Order #" + order.getOrderId()
                + " of amount " + order.getFinalAmount() + " is successful ✅";

        try{
            twilioService.sendSms(order.getCustomer().getMobileNo(), message);
            twilioService.sendWhatsapp(order.getCustomer().getMobileNo(), message);
        } catch (Exception e) {
            System.out.println("faild");
        }

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

}
