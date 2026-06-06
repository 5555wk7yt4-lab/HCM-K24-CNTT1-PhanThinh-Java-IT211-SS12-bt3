package com.example.it211ss12_bt3.service;

import com.example.it211ss12_bt3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        // Since OrderService uses an internal ArrayList, we need to clear it or start fresh
        // However, InjectMocks creates a new instance for each test if not static.
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        orderService.addOrder(new Order(null, "John", "Laptop", 1, 1000.0));
        List<Order> orders = orderService.getAllOrders();
        assertFalse(orders.isEmpty());
        assertEquals(1, orders.size());
    }

    @Test
    void getOrderById_Found() {
        Order saved = orderService.addOrder(new Order(null, "John", "Laptop", 1, 1000.0));
        Order found = orderService.getOrderById(saved.getId());
        assertNotNull(found);
        assertEquals(saved.getId(), found.getId());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(99L));
    }

    @Test
    void addOrder_Success() {
        Order order = new Order(null, "Alice", "Phone", 2, 500.0);
        Order saved = orderService.addOrder(order);
        assertNotNull(saved.getId());
        assertEquals("Alice", saved.getCustomerName());
    }

    @Test
    void updateOrder_Success() {
        Order saved = orderService.addOrder(new Order(null, "John", "Laptop", 1, 1000.0));
        Order updateInfo = new Order(null, "John Doe", "MacBook", 1, 1200.0);
        
        Order updated = orderService.updateOrder(saved.getId(), updateInfo);
        
        assertEquals("John Doe", updated.getCustomerName());
        assertEquals("MacBook", updated.getProduct());
        assertEquals(1200.0, updated.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        Order saved = orderService.addOrder(new Order(null, "John", "Laptop", 1, 1000.0));
        int initialSize = orderService.getAllOrders().size();
        
        orderService.deleteOrder(saved.getId());
        
        assertEquals(initialSize - 1, orderService.getAllOrders().size());
        assertThrows(RuntimeException.class, () -> orderService.getOrderById(saved.getId()));
    }
}
