package com.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentGateway gateway;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(gateway);
    }
    @Test
void shouldCreateOrderWhenPaymentSucceeds() {
    when(gateway.charge("C1", 50.0)).thenReturn(true);

    Order order = orderService.checkout("C1", 1, 50);

    assertEquals("C1", order.getCustomerId());
    assertEquals(50.0, order.getTotal());
    assertEquals("PAID", order.getStatus());

    verify(gateway).charge("C1", 50.0);
}
@Test
void shouldRejectMissingCustomerId() {
    assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout(null, 1, 50));

    verifyNoInteractions(gateway);
}
@Test
void shouldRejectBlankCustomerId() {
    assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout(" ", 1, 50));

    verifyNoInteractions(gateway);
}
@Test
void shouldRejectZeroQuantity() {
    assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout("C1", 0, 50));

    verifyNoInteractions(gateway);
}
@Test
void shouldRejectNegativeQuantity() {
    assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout("C1", -1, 50));

    verifyNoInteractions(gateway);
}
@Test
void shouldRejectZeroUnitPrice() {
    assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout("C1", 1, 0));

    verifyNoInteractions(gateway);
}
@Test
void shouldRejectNegativeUnitPrice() {
    assertThrows(IllegalArgumentException.class,
            () -> orderService.checkout("C1", 1, -10));

    verifyNoInteractions(gateway);
}
@Test
void shouldNotApplyDiscountWhenSubtotalIsExactly100() {
    when(gateway.charge("C1", 100.0)).thenReturn(true);

    Order order = orderService.checkout("C1", 2, 50);

    assertEquals(100.0, order.getTotal(), 0.001);

    verify(gateway).charge("C1", 100.0);
}
@Test
void shouldApplyDiscountWhenSubtotalIsAbove100() {
    when(gateway.charge("C1", 90.009)).thenReturn(true);

    Order order = orderService.checkout("C1", 1, 100.01);

    assertEquals(90.009, order.getTotal(), 0.001);

    verify(gateway).charge("C1", 90.009);

}
}