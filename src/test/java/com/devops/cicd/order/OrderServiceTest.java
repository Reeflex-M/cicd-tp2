package com.devops.cicd.order;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private final OrderService orderService = new OrderService();

    @Nested
    @DisplayName("Validation des données")
    class ValidationTests {

        @Test
        void shouldThrowWhenOrderIsNull() {
            assertThrows(IllegalArgumentException.class, () -> {
                orderService.computeTotal(null);
            }, "order must not be null");
        }

        @Test
        void shouldThrowWhenQuantityIsInvalid() {
            Order order = new Order("ORD-001", 0, 10.0, false);
            assertThrows(IllegalArgumentException.class, () -> {
                orderService.computeTotal(order);
            }, "quantity must be > 0");
        }
    }

    @Nested
    @DisplayName("Calculs métier")
    class BusinessLogicTests {

        @Test
        void shouldComputeSimpleTotal() {
            Order order = new Order("ORD-1", 2, 10.0, false);
            assertEquals(20.00, orderService.computeTotal(order));
        }
    }
}