package com.example.testing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OrderServiceTest {

    // Teste: processOrder retorna true quando o pagamento é aprovado
    @Test
    @DisplayName("processOrder returns true when payment is approved")
    void processOrderApproved() {
        PaymentProcessor paymentProcessor = Mockito.mock(PaymentProcessor.class);
        when(paymentProcessor.processPayment(100.0)).thenReturn(true);

        OrderService orderService = new OrderService(paymentProcessor);

        assertTrue(orderService.processOrder(100.0));
        verify(paymentProcessor, times(1)).processPayment(100.0);
    }

    // Teste: processOrder retorna false quando o pagamento é recusado
    @Test
    @DisplayName("processOrder returns false when payment is declined")
    void processOrderDeclined() {
        PaymentProcessor paymentProcessor = Mockito.mock(PaymentProcessor.class);
        when(paymentProcessor.processPayment(55.0)).thenReturn(false);

        OrderService orderService = new OrderService(paymentProcessor);

        assertFalse(orderService.processOrder(55.0));
        verify(paymentProcessor, times(1)).processPayment(55.0);
    }
}

