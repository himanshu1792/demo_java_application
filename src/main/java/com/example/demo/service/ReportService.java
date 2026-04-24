package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * Reporting service with several migration hot-spots:
 * - String concatenation in a loop -> Collectors.joining / String.join
 * - Arrays.asList literals -> List.of
 * - Repeated String concatenation -> text blocks + String.formatted
 */
@Service
public class ReportService {

    private final UserService userService;
    private final OrderService orderService;

    @Autowired
    public ReportService(UserService userService, OrderService orderService) {
        this.userService = userService;
        this.orderService = orderService;
    }

    public String buildUsernameList() {
        // Manual string building — Collectors.joining(", ") candidate
        List<String> names = userService.activeUsernames();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(names.get(i));
        }
        return sb.toString();
    }

    public List<String> allowedStatuses() {
        // Arrays.asList — List.of
        return Arrays.asList("PAID", "PENDING", "REFUNDED", "CANCELLED");
    }

    public String buildOrderReport() {
        // Repeated concatenation + "\n" — text block + String.formatted candidate
        List<Order> orders = orderService.sortedByAmountDescending();
        String report = "=== Order Report ===\n";
        report += "Total orders: " + orders.size() + "\n";
        BigDecimal total = BigDecimal.ZERO;
        for (Order o : orders) {
            report += "  #" + o.getId() + " user=" + o.getUserId() + " amount=" + o.getAmount() + " status=" + o.getStatus() + "\n";
            total = total.add(o.getAmount());
        }
        report += "Grand total: " + total + "\n";
        report += "=== end ===";
        return report;
    }

    public String describeUserRole(Long userId) {
        // Verbose null handling — Optional chain
        User u = userService.findById(userId);
        if (u == null) {
            return "User not found";
        }
        String role = u.getRole();
        if (role == null) {
            return "No role assigned";
        }
        return "Role: " + role.toUpperCase();
    }
}
