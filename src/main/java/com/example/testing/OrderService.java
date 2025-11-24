package com.example.testing;

// Serviço responsável por administrar pagamentos de pedidos
public class OrderService {

    private final PaymentProcessor paymentProcessor;

    public OrderService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public boolean processOrder(double amount) {
        if (paymentProcessor.processPayment(amount)) {
            System.out.println("Pedido confirmado.");
            return true;
        }

        System.out.println("Pagamento recusado.");
        return false;
    }
}

