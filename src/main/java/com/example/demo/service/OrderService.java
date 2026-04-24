package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.repository.InMemoryOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Order service. Contains:
 * - Anonymous Comparator -> lambda / Comparator.comparing
 * - Manual group-by loop -> Collectors.groupingBy
 * - if/else chain -> switch expression
 * - instanceof + cast -> pattern matching
 */
@Service
public class OrderService {

    private final InMemoryOrderRepository repo;

    @Autowired
    public OrderService(InMemoryOrderRepository repo) {
        this.repo = repo;
    }

    public List<Order> sortedByAmountDescending() {
        List<Order> copy = new ArrayList<Order>(repo.findAll());
        // Anonymous inner class — should be a lambda or Comparator.comparing(...).reversed()
        Collections.sort(copy, new Comparator<Order>() {
            @Override
            public int compare(Order a, Order b) {
                return b.getAmount().compareTo(a.getAmount());
            }
        });
        return copy;
    }

    public Map<String, List<Order>> groupByStatus() {
        Map<String, List<Order>> grouped = new HashMap<String, List<Order>>();
        for (Order o : repo.findAll()) {
            List<Order> bucket = grouped.get(o.getStatus());
            if (bucket == null) {
                bucket = new ArrayList<Order>();
                grouped.put(o.getStatus(), bucket);
            }
            bucket.add(o);
        }
        return grouped;
    }

    public String statusLabel(String status) {
        // Classic if/else — switch expression candidate
        if (status == null) {
            return "Unknown";
        } else if (status.equals("PAID")) {
            return "Completed payment";
        } else if (status.equals("PENDING")) {
            return "Awaiting payment";
        } else if (status.equals("REFUNDED")) {
            return "Refunded to customer";
        } else {
            return "Unknown status: " + status;
        }
    }

    public BigDecimal describePayload(Object payload) {
        // instanceof + cast — pattern matching candidate
        if (payload instanceof Order) {
            Order o = (Order) payload;
            return o.getAmount();
        } else if (payload instanceof BigDecimal) {
            BigDecimal b = (BigDecimal) payload;
            return b;
        } else if (payload instanceof Number) {
            Number n = (Number) payload;
            return new BigDecimal(n.toString());
        }
        return BigDecimal.ZERO;
    }
}
