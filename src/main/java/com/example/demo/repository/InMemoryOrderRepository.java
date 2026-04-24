package com.example.demo.repository;

import com.example.demo.model.Order;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * In-memory order store. Lots of legacy patterns:
 * - Arrays.asList + imperative loops
 * - Calendar for date math
 * - SimpleDateFormat-era java.util.Date
 */
@Repository
public class InMemoryOrderRepository {

    private final List<Order> orders;

    public InMemoryOrderRepository() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -7);
        Date weekAgo = cal.getTime();

        // Arrays.asList — should be List.of
        this.orders = new ArrayList<Order>(Arrays.asList(
                new Order(100L, 1L, new BigDecimal("49.99"), "PAID",    weekAgo),
                new Order(101L, 2L, new BigDecimal("19.50"), "PENDING", new Date()),
                new Order(102L, 1L, new BigDecimal("150.00"), "PAID",   new Date()),
                new Order(103L, 3L, new BigDecimal("9.99"),   "REFUNDED", weekAgo),
                new Order(104L, 2L, new BigDecimal("299.00"), "PAID",    new Date()),
                new Order(105L, 4L, new BigDecimal("75.25"),  "PENDING", new Date()),
                new Order(106L, 5L, new BigDecimal("500.00"), "PAID",    new Date())
        ));
    }

    public List<Order> findAll() {
        return new ArrayList<Order>(orders);
    }

    public List<Order> findByUserId(Long userId) {
        // Imperative filter — stream candidate
        List<Order> result = new ArrayList<Order>();
        for (Order o : orders) {
            if (o.getUserId().equals(userId)) {
                result.add(o);
            }
        }
        return result;
    }

    public List<Order> findByStatus(String status) {
        List<Order> result = new ArrayList<Order>();
        for (Order o : orders) {
            if (o.getStatus().equals(status)) {
                result.add(o);
            }
        }
        return result;
    }

    public BigDecimal totalRevenue() {
        // Imperative sum — should be stream().map(Order::getAmount).reduce(ZERO, BigDecimal::add)
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < orders.size(); i++) {
            if ("PAID".equals(orders.get(i).getStatus())) {
                total = total.add(orders.get(i).getAmount());
            }
        }
        return total;
    }
}
