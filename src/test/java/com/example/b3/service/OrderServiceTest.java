package com.example.b3.service;

import com.example.b3.model.Order;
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
        // Clear all orders before each test for isolation
        orderService.getAllOrders().clear();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        // Arrange
        Order order = new Order(null, "John Doe", "Laptop", 1, 1500.0);
        orderService.addOrder(order);

        // Act
        List<Order> result = orderService.getAllOrders();

        // Assert
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void getOrderById_Found() {
        // Arrange
        Order order = new Order(null, "John Doe", "Laptop", 1, 1500.0);
        Order savedOrder = orderService.addOrder(order);

        // Act
        Order result = orderService.getOrderById(savedOrder.getId());

        // Assert
        assertNotNull(result);
        assertEquals(savedOrder.getId(), result.getId());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> orderService.getOrderById(999L));
        assertEquals("Order not found", exception.getMessage());
    }

    @Test
    void addOrder_Success() {
        // Arrange
        Order order = new Order(null, "Jane Doe", "Phone", 2, 1000.0);

        // Act
        Order savedOrder = orderService.addOrder(order);

        // Assert
        assertNotNull(savedOrder.getId());
        assertEquals("Jane Doe", savedOrder.getCustomerName());
        assertEquals(1, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        // Arrange
        Order order = new Order(null, "John Doe", "Laptop", 1, 1500.0);
        Order savedOrder = orderService.addOrder(order);

        Order updatedInfo = new Order(null, "John Update", "Desktop", 2, 2000.0);

        // Act
        Order result = orderService.updateOrder(savedOrder.getId(), updatedInfo);

        // Assert
        assertEquals("John Update", result.getCustomerName());
        assertEquals("Desktop", result.getProduct());
        assertEquals(2, result.getQuantity());
        assertEquals(2000.0, result.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        // Arrange
        Order order = new Order(null, "John Doe", "Laptop", 1, 1500.0);
        Order savedOrder = orderService.addOrder(order);
        assertEquals(1, orderService.getAllOrders().size());

        // Act
        orderService.deleteOrder(savedOrder.getId());

        // Assert
        assertEquals(0, orderService.getAllOrders().size());
    }
}

