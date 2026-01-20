package com.devops.cicd.order;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class OrderService {

    public static final double PRIORITY_FEE = 9.99;

    public double computeTotal(Order order) {
        OrderValidator.validate(order);

        double total = order.getQuantity() * order.getUnitPrice();

        if (total >= 100.0) {
            total = total * 0.95;
        }

        if (order.isPriority()) {
            total = total + PRIORITY_FEE;
        }
        
        return BigDecimal.valueOf(total)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }
}